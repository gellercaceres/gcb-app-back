package gcb_app.demo.infrastructure.adapter.out.persistence.adapter;

import gcb_app.demo.domain.model.User;
import gcb_app.demo.infrastructure.adapter.out.persistence.GenericRepositoryAdapter;
import gcb_app.demo.infrastructure.adapter.out.persistence.entity.UserEntity;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.UserMapper;
import gcb_app.demo.infrastructure.adapter.out.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRepositoryAdapter extends GenericRepositoryAdapter<User, UserEntity, Long> {

    public UserRepositoryAdapter(UserJpaRepository repository, UserMapper mapper) {
        super(repository, mapper);
    }
}

