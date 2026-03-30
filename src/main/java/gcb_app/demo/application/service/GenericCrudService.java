package gcb_app.demo.application.service;

import gcb_app.demo.domain.model.Identifiable;
import gcb_app.demo.domain.port.in.CrudUseCase;
import gcb_app.demo.domain.port.out.CrudPort;
import java.util.List;
import java.util.Optional;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

public class GenericCrudService<T extends Identifiable<ID>, ID> implements CrudUseCase<T, ID> {

    private final CrudPort<T, ID> crudPort;

    public GenericCrudService(CrudPort<T, ID> crudPort) {
        this.crudPort = crudPort;
    }

    @Override
    public List<T> findAll() {
        return crudPort.findAll();
    }

    @Override
    public Optional<T> findById(ID id) {
        return crudPort.findById(id);
    }

    @Override
    public T create(T item) {
        return crudPort.save(item);
    }

    @Override
    public T update(ID id, T item) {
        if (!crudPort.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Resource not found: " + id);
        }
        item.setId(id);
        return crudPort.save(item);
    }

    @Override
    public void delete(ID id) {
        if (!crudPort.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Resource not found: " + id);
        }
        crudPort.deleteById(id);
    }
}
