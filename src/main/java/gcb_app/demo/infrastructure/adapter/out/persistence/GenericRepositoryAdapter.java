package gcb_app.demo.infrastructure.adapter.out.persistence;

import gcb_app.demo.domain.port.out.CrudPort;
import gcb_app.demo.infrastructure.adapter.out.persistence.mapper.DomainMapper;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public class GenericRepositoryAdapter<D, E, ID> implements CrudPort<D, ID> {

    private final JpaRepository<E, ID> repository;
    private final DomainMapper<D, E> mapper;

    public GenericRepositoryAdapter(JpaRepository<E, ID> repository, DomainMapper<D, E> mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<D> findAll() {
        return repository.findAll().stream().map(mapper::toDomain).toList();
    }

    @Override
    public Optional<D> findById(ID id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    public D save(D item) {
        E saved = repository.save(mapper.toEntity(item));
        return mapper.toDomain(saved);
    }

    @Override
    public boolean existsById(ID id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(ID id) {
        repository.deleteById(id);
    }
}
