package kg.dev.config;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class ApiKeyAuthToken extends AbstractAuthenticationToken {

    private final String apiKey;
    private final String username;

    public ApiKeyAuthToken(String apiKey) {
        super(null);
        this.apiKey = apiKey;
        this.username = null;
        setAuthenticated(false); // must use super.setAuthenticated(false)
    }

    public ApiKeyAuthToken(String apiKey, String username, Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.apiKey = apiKey;
        this.username = username;
        super.setAuthenticated(true); // must use super.setAuthenticated(true)
    }

    @Override
    public Object getCredentials() {
        return this.apiKey;
    }

    @Override
    public Object getPrincipal() {
        return this.username;
    }
}
