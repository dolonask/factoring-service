package kg.dev.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "regions")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public Region() {
    }

    public Region(Long id) {
        this.id = id;
    }
}
