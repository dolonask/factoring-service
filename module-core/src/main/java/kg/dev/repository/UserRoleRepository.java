package kg.dev.repository;

import kg.dev.entities.UserRole;
import kg.dev.entities.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    UserRole findByName(RoleName roleName);
}
