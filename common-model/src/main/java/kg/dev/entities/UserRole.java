package kg.dev.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "user_roles")
public class UserRole {
    @Id
    @TableGenerator(
            name = "roleGen",
            table = "ID_GEN",
            pkColumnName = "GEN_KEY",
            valueColumnName = "GEN_VALUE",
            pkColumnValue = "ROLE_ID",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "roleGen")
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

}
