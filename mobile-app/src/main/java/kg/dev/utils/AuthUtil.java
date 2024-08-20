package kg.dev.utils;

import kg.dev.exception.AuthException;
import kg.dev.model.UserAuth;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuthUtil {

    public static Long getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.getPrincipal() instanceof UserAuth) {
            UserAuth userAuth = (UserAuth) authentication.getPrincipal();
            return userAuth.getUserId();
        }

        throw new AuthException(HttpStatus.UNAUTHORIZED.value(), "Пользователь не авторизован");
    }
}
