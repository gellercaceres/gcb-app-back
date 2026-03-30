package gcb_app.demo.infrastructure.adapter.in.web;

import gcb_app.demo.domain.model.Identifiable;
import gcb_app.demo.domain.port.in.CrudUseCase;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

public abstract class GenericCrudController<T extends Identifiable<ID>, ID> {

    private final CrudUseCase<T, ID> useCase;

    protected GenericCrudController(CrudUseCase<T, ID> useCase) {
        this.useCase = useCase;
    }

    @GetMapping
    public List<T> findAll() {
        return useCase.findAll();
    }

    @GetMapping("/{id}")
    public T findById(@PathVariable ID id) {
        return useCase.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Resource not found: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public T create(@RequestBody T body) {
        return useCase.create(body);
    }

    @PutMapping("/{id}")
    public T update(@PathVariable ID id, @RequestBody T body) {
        return useCase.update(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable ID id) {
        useCase.delete(id);
    }
}
