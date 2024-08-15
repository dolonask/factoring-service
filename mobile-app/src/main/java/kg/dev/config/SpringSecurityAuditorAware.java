package kg.dev.config;

import kg.dev.entities.User;
import kg.dev.model.UserAuth;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
class SpringSecurityAuditorAware implements AuditorAware<User> {

    @Override
    public Optional<User> getCurrentAuditor() {
        return Optional.ofNullable(SecurityContextHolder.getContext())
                .map(SecurityContext::getAuthentication)
                .filter(Authentication::isAuthenticated)
                .map(Authentication::getPrincipal)
                .map(principal -> {
                    if (principal instanceof UserAuth) {
                        return mapUserAuthToUser((UserAuth) principal);
                    } else if (principal instanceof User) {
                        return (User) principal;
                    } else {
                        return null;
                    }
                });
    }

    private User mapUserAuthToUser(UserAuth userAuth) {
        // Implement the logic to map UserAuth to User
        User user = new User();
        user.setId(userAuth.getUserId()); // assuming UserAuth has userId field
        user.setUsername(userAuth.getUsername()); // assuming UserAuth has a username field
        // Populate other fields as needed
        return user;
    }
}