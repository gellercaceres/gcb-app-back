package gcb_app.demo.domain.model;

public interface Identifiable<ID> {

    ID getId();

    void setId(ID id);
}
