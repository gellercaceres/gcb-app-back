package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.InventoryMovement;
import gcb_app.demo.domain.model.Product;
import gcb_app.demo.domain.model.Sale;
import gcb_app.demo.domain.model.SaleDetail;
import gcb_app.demo.infrastructure.adapter.in.web.dto.CreateSaleRequest;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.SaleRepositoryAdapter;
import gcb_app.demo.infrastructure.security.TenantContext;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SaleService extends GenericCrudService<Sale, Long> {

    private final ProductService productService;
    private final SaleDetailService saleDetailService;
    private final InventoryMovementService inventoryMovementService;

    public SaleService(
            SaleRepositoryAdapter repositoryAdapter,
            ProductService productService,
            SaleDetailService saleDetailService,
            InventoryMovementService inventoryMovementService) {
        super(repositoryAdapter);
        this.productService = productService;
        this.saleDetailService = saleDetailService;
        this.inventoryMovementService = inventoryMovementService;
    }

    @Transactional
    public Sale createSaleWithDetails(CreateSaleRequest request) {
        Long currentStoreId = requireStoreId();
        
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sale must have at least one item");
        }
        
        // Validate all products exist and have enough stock
        BigDecimal subtotal = BigDecimal.ZERO;
        for (CreateSaleRequest.SaleItemRequest item : request.getItems()) {
            Product product = productService.findById(item.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                            "Product not found: " + item.getProductId()));
            
            if (product.getStock() < item.getQuantity()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, 
                        "Insufficient stock for product: " + product.getName());
            }
            
            BigDecimal itemPrice = item.getPrice() != null ? item.getPrice() : product.getSalePrice();
            BigDecimal itemTotal = itemPrice.multiply(new BigDecimal(item.getQuantity()));
            subtotal = subtotal.add(itemTotal);
        }
        
        // Create the sale header
        Sale sale = new Sale();
        sale.setStoreId(currentStoreId);
        sale.setCustomerId(request.getCustomerId());
        sale.setUserId(request.getUserId());
        sale.setPaymentMethod(request.getPaymentMethod());
        sale.setSaleDate(request.getSaleDate() != null ? request.getSaleDate() : LocalDateTime.now());
        sale.setDiscount(request.getDiscount() != null ? request.getDiscount() : BigDecimal.ZERO);
        sale.setStatus(request.getStatus() != null && !request.getStatus().isBlank() ? request.getStatus() : "COMPLETED");
        
        BigDecimal total = subtotal.subtract(sale.getDiscount());
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            total = BigDecimal.ZERO;
        }
        sale.setSubtotal(subtotal);
        sale.setTotal(total);
        
        LocalDateTime now = LocalDateTime.now();
        sale.setCreatedAt(now);
        sale.setUpdatedAt(now);
        
        // Save the sale
        Sale savedSale = super.create(sale);
        
        // Create sale details and update inventory
        for (CreateSaleRequest.SaleItemRequest item : request.getItems()) {
            // Fetch fresh product state
            Product product = productService.findById(item.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, 
                            "Product not found: " + item.getProductId()));
            
            // Create sale detail
            SaleDetail detail = new SaleDetail();
            detail.setSaleId(savedSale.getId());
            detail.setProductId(item.getProductId());
            detail.setQuantity(item.getQuantity());
            BigDecimal itemPrice = item.getPrice() != null ? item.getPrice() : product.getSalePrice();
            detail.setPrice(itemPrice);
            detail.setTotal(itemPrice.multiply(new BigDecimal(item.getQuantity())));
            detail.setCreatedAt(now);
            
            try {
                saleDetailService.create(detail);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, 
                        "Failed to create sale detail: " + e.getMessage());
            }
            
            // Decrement product stock
            product.setStock(product.getStock() - item.getQuantity());
            product.setUpdatedAt(now);
            try {
                productService.update(product.getId(), product);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, 
                        "Failed to update product stock: " + e.getMessage());
            }
            
            // Register inventory movement
            InventoryMovement movement = new InventoryMovement();
            movement.setStoreId(currentStoreId);
            movement.setProductId(item.getProductId());
            movement.setType("OUT");
            movement.setQuantity(item.getQuantity());
            movement.setReason("SALE_" + savedSale.getId());
            movement.setCreatedAt(now);
            
            try {
                inventoryMovementService.create(movement);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, 
                        "Failed to create inventory movement: " + e.getMessage());
            }
        }
        
        return savedSale;
    }

    @Override
    public Sale create(Sale item) {
        Long currentStoreId = requireStoreId();
        item.setStoreId(currentStoreId);
        
        // Set default values if not provided
        if (item.getSaleDate() == null) {
            item.setSaleDate(LocalDateTime.now());
        }
        if (item.getStatus() == null || item.getStatus().isBlank()) {
            item.setStatus("COMPLETED");
        }
        if (item.getDiscount() == null) {
            item.setDiscount(BigDecimal.ZERO);
        }
        
        item.setCreatedAt(LocalDateTime.now());
        item.setUpdatedAt(LocalDateTime.now());
        
        return super.create(item);
    }

    @Override
    public List<Sale> findAll() {
        Long currentStoreId = requireStoreId();
        return super.findAll().stream()
                .filter(sale -> currentStoreId.equals(sale.getStoreId()))
                .toList();
    }

    @Override
    public Optional<Sale> findById(Long id) {
        Long currentStoreId = requireStoreId();
        return super.findById(id)
                .filter(sale -> currentStoreId.equals(sale.getStoreId()));
    }

    @Override
    public Sale update(Long id, Sale item) {
        Long currentStoreId = requireStoreId();
        Optional<Sale> existing = super.findById(id);
        
        if (existing.isEmpty() || !currentStoreId.equals(existing.get().getStoreId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "You do not have permission to update this sale");
        }
        
        item.setId(id);
        item.setStoreId(currentStoreId);
        item.setCreatedAt(existing.get().getCreatedAt());
        item.setUpdatedAt(LocalDateTime.now());
        
        return super.update(id, item);
    }

    @Override
    public void delete(Long id) {
        Long currentStoreId = requireStoreId();
        Optional<Sale> existing = super.findById(id);
        
        if (existing.isEmpty() || !currentStoreId.equals(existing.get().getStoreId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "You do not have permission to delete this sale");
        }
        
        super.delete(id);
    }

    private Long requireStoreId() {
        Long storeId = TenantContext.getStoreId();
        if (storeId == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, 
                    "Tenant context not found");
        }
        return storeId;
    }
}

