package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.User;
import gcb_app.demo.infrastructure.adapter.out.persistence.adapter.UserRepositoryAdapter;
import org.springframework.stereotype.Service;

@Service
public class UserService extends GenericCrudService<User, Long> {

    public UserService(UserRepositoryAdapter repositoryAdapter) {
        super(repositoryAdapter);
    }
}

