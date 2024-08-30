package kg.dev.service;

import jakarta.persistence.EntityNotFoundException;
import kg.dev.entities.User;
import kg.dev.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("User with id " + id + " not found"));
    }
}
