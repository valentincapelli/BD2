package unlp.info.bd2.model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "stop")
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @ManyToMany(mappedBy="stops")
    private List<Route> routes = new ArrayList<>();

    public void addRoute(Route r){
        routes.add(r);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Route> getRoutes(){ return this.routes; }

    public void setRoute(Route persistedRoute) {
        if (persistedRoute != null && !this.routes.contains(persistedRoute)) {
            this.routes.add(persistedRoute);
        }
    }
}
