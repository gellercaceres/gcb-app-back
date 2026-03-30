package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.CategoryService;
import gcb_app.demo.domain.model.Category;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController extends GenericCrudController<Category, Long> {

    public CategoryController(CategoryService service) {
        super(service);
    }
}

