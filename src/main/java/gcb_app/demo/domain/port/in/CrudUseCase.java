package gcb_app.demo.domain.port.in;

import java.util.List;
import java.util.Optional;

public interface CrudUseCase<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    T create(T item);

    T update(ID id, T item);

    void delete(ID id);
}
