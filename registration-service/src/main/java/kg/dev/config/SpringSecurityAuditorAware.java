package kg.dev.config;

import kg.dev.entities.User;
import kg.dev.model.CustomUserDetails;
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
                    if (principal instanceof CustomUserDetails) {
                        return mapUserAuthToUser((CustomUserDetails) principal);
                    } else if (principal instanceof User) {
                        return (User) principal;
                    } else {
                        return null;
                    }
                });
    }

    private User mapUserAuthToUser(CustomUserDetails userAuth) {
        User user = new User();
        user.setId(userAuth.getUserId());
        user.setUsername(userAuth.getUsername());
        return user;
    }
}