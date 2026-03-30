package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.ProductService;
import gcb_app.demo.domain.model.Product;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController extends GenericCrudController<Product, Long> {

    public ProductController(ProductService service) {
        super(service);
    }
}

