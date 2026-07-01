import java.util.Objects;

public class Emp {
    private Integer id;
    private String name;

    public Emp(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Emp emp = (Emp) o;
        return Objects.equals(id, emp.id) && Objects.equals(name, emp.name);
    }

    @Override
    public int hashCode() {
        // return this.id ;
        return Objects.hash(name,id);
    }
}
