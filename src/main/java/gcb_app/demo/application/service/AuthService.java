package gcb_app.demo.application.service;

import gcb_app.demo.infrastructure.adapter.in.web.dto.AuthResponse;
import gcb_app.demo.infrastructure.adapter.in.web.dto.LoginRequest;
import gcb_app.demo.infrastructure.adapter.in.web.dto.RegisterAdminRequest;
import gcb_app.demo.infrastructure.adapter.in.web.dto.RegisterStoreAdminRequest;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.StoreEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.UserEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.StoreJpaRepository;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.UserJpaRepository;
import gcb_app.demo.infrastructure.security.JwtService;
import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class AuthService {

    private final StoreJpaRepository storeRepository;
    private final UserJpaRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    public AuthService(
            StoreJpaRepository storeRepository,
            UserJpaRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService,
            JwtService jwtService) {
        this.storeRepository = storeRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse registerStoreWithAdmin(RegisterStoreAdminRequest req) {
        if (storeRepository.existsByEmail(req.storeEmail())) {
            throw new ResponseStatusException(BAD_REQUEST, "Store email already exists");
        }
        if (userRepository.existsByEmail(req.adminEmail())) {
            throw new ResponseStatusException(BAD_REQUEST, "Admin email already exists");
        }

        LocalDateTime now = LocalDateTime.now();

        StoreEntity store = new StoreEntity();
        store.setName(req.storeName());
        store.setRuc(req.storeRuc());
        store.setPhone(req.storePhone());
        store.setEmail(req.storeEmail());
        store.setAddress(req.storeAddress());
        store.setPlan(req.plan());
        store.setStatus("ACTIVE");
        store.setCreatedAt(now);
        store.setUpdatedAt(now);

        StoreEntity savedStore = storeRepository.save(store);

        UserEntity admin = new UserEntity();
        admin.setStoreId(savedStore.getId());
        admin.setName(req.adminName());
        admin.setEmail(req.adminEmail());
        admin.setPassword(passwordEncoder.encode(req.adminPassword()));
        admin.setRole("ADMIN");
        admin.setStatus("ACTIVE");
        admin.setCreatedAt(now);
        admin.setUpdatedAt(now);

        UserEntity savedAdmin = userRepository.save(admin);

        return buildAuthResponse(savedAdmin);
    }

    @Transactional
    public AuthResponse registerAdmin(RegisterAdminRequest req) {
        StoreEntity store = storeRepository.findById(req.storeId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Store not found: " + req.storeId()));

        if (userRepository.existsByEmail(req.email())) {
            throw new ResponseStatusException(BAD_REQUEST, "Admin email already exists");
        }

        LocalDateTime now = LocalDateTime.now();
        UserEntity admin = new UserEntity();
        admin.setStoreId(store.getId());
        admin.setName(req.name());
        admin.setEmail(req.email());
        admin.setPassword(passwordEncoder.encode(req.password()));
        admin.setRole("ADMIN");
        admin.setStatus("ACTIVE");
        admin.setCreatedAt(now);
        admin.setUpdatedAt(now);

        UserEntity savedAdmin = userRepository.save(admin);
        return buildAuthResponse(savedAdmin);
    }

    public AuthResponse login(LoginRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        } catch (BadCredentialsException ex) {
            throw new ResponseStatusException(BAD_REQUEST, "Invalid email or password");
        }

        UserEntity user = userRepository.findByEmail(req.email())
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid email or password"));

        return buildAuthResponse(user);
    }

    private AuthResponse buildAuthResponse(UserEntity user) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        String token = jwtService.generateToken(userDetails, Map.of(
                "uid", user.getId(),
                "storeId", user.getStoreId(),
                "role", user.getRole()));

        return new AuthResponse(token, user.getId(), user.getStoreId(), user.getEmail(), user.getRole());
    }
}
