package kg.dev.service;

import jakarta.servlet.http.HttpServletRequest;
import kg.dev.config.ApiKeyAuthToken;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ApiKeyService {

    // A simple in-memory store for API keys and their associated users
    private final Map<String, String> apiKeysStore = new HashMap<>();
    private static final String AUTH_TOKEN_HEADER_NAME = "X-API-KEY";

    public ApiKeyService() {
        // Prepopulate with some example API keys and usernames
        apiKeysStore.put("example-api-key-1", "user1");
        apiKeysStore.put("example-api-key-2", "user2");
        apiKeysStore.put("example-api-key-3", "user3");
    }

    public static Authentication getAuthentication(HttpServletRequest request) {
        String apiKey = request.getHeader(AUTH_TOKEN_HEADER_NAME);
        if (apiKey == null || !apiKey.contains(apiKey)) {
            throw new BadCredentialsException("Invalid API Key");
        }

        return new ApiKeyAuthToken(apiKey, "default", AuthorityUtils.NO_AUTHORITIES);
    }
}
