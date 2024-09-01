package kg.dev.service;

import kg.dev.entities.User;
import kg.dev.entities.UserRole;
import kg.dev.entities.enums.RoleName;
import kg.dev.commonmodel.EmployeeDTO;
import kg.dev.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleService userRoleService;

    public User fetchOrCreate(String username, String password, String name, String email, RoleName roleName, String pin) {
        Optional<User> userOptional = userRepository.findByUsername(username);

        if (userOptional.isPresent()) {
            return userOptional.get();
        }

        User user = new User();
        user.setUsername(username);
        user.setPhone(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setName(name);
        user.setEmail(email);
        user.setRole(userRoleService.findByName(roleName));
        user.setPin(pin);
        userRepository.save(user);
        return user;
    }

    public Optional<User> findById(Long clientId) {
        return userRepository.findById(clientId);
    }

    public List<User> fetchOrCreateBatch(List<EmployeeDTO> employees, RoleName roleName) {
        List<User> usersToSave = new ArrayList<>();

        List<String> usernames = employees.stream()
                .map(EmployeeDTO::getUsername)
                .collect(Collectors.toList());

        List<User> users = userRepository.findAllByUsernameIn(usernames);
        Map<String, User> existingUsersMap = users.stream()
                .collect(Collectors.toMap(User::getUsername, user -> user));

        UserRole userRole = userRoleService.findByName(roleName);

        for (EmployeeDTO employeeDTO : employees) {
            User user = existingUsersMap.get(employeeDTO.getUsername());
            if (user == null) {
                user = new User();
                user.setUsername(employeeDTO.getUsername());
                user.setEmail(employeeDTO.getEmail());
                user.setName(employeeDTO.getName());
                user.setCreatedAt(employeeDTO.getCreatedAt());
                user.setUpdatedAt(employeeDTO.getUpdatedAt());
                user.setDeletedAt(employeeDTO.getDeletedAt());
                user.setDateOfRegistration(LocalDateTime.now());
                user.setRole(userRole);
                // Add the new User to the list of users to be saved
                usersToSave.add(user);
            } else {
                log.warn("Existing user by username: {}", user.getUsername());
            }
        }
        userRepository.saveAll(usersToSave);

        users.addAll(usersToSave);

        return users;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public User save(User user) {
        return userRepository.save(user);
    }
}
