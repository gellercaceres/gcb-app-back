package gcb_app.demo.domain.port.out;

import java.util.List;
import java.util.Optional;

public interface CrudPort<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    T save(T item);

    boolean existsById(ID id);

    void deleteById(ID id);
}
