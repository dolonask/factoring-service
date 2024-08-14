package kg.dev.service;

import kg.dev.entities.UserRole;
import kg.dev.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserRoleService {
    private final UserRoleRepository userRoleRepository;

    public UserRole findByName(String name) {
        return userRoleRepository.findByName(name);
    }
}
