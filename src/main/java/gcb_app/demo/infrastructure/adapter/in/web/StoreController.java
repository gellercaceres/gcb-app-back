package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.StoreService;
import gcb_app.demo.domain.model.Store;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    private final StoreService service;

    public StoreController(StoreService service) {
        this.service = service;
    }

    @GetMapping
    public Store findCurrentStore() {
        return service.findCurrentStore();
    }
}

