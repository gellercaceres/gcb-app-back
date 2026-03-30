package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.application.service.UserService;
import gcb_app.demo.domain.model.User;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController extends GenericCrudController<User, Long> {

    public UserController(UserService service) {
        super(service);
    }
}

