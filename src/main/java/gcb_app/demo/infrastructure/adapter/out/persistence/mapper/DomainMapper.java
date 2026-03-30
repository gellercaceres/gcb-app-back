package gcb_app.demo.infrastructure.adapter.out.persistence.mapper;

public interface DomainMapper<D, E> {

    D toDomain(E entity);

    E toEntity(D domain);
}
