package kg.dev.service;

import jakarta.servlet.http.HttpServletRequest;
import kg.dev.config.ApiKeyAuthToken;
import kg.dev.entities.ApiKey;
import kg.dev.repository.ApiKeyRepository;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;


@Service
public class ApiKeyService {

    private static final String AUTH_TOKEN_HEADER_NAME = "X-API-KEY";

    private static ApiKeyRepository apiKeyRepository;

    public ApiKeyService(ApiKeyRepository apiKeyRepository) {
        this.apiKeyRepository = apiKeyRepository;
    }

    public static Authentication getAuthentication(HttpServletRequest request) {
        String apiKey = request.getHeader(AUTH_TOKEN_HEADER_NAME);
        if (apiKey == null || !apiKey.contains(apiKey)) {
            throw new BadCredentialsException("Invalid API Key");
        }

        Optional<ApiKey> apiKeyEntityOpt = apiKeyRepository.findByKeyValue(apiKey);

        if (apiKeyEntityOpt.isEmpty()) {
            throw new BadCredentialsException("Invalid API Key");
        }

        ApiKey apiKeyEntity = apiKeyEntityOpt.get();

        if (!apiKeyEntity.isActive()) {
            throw new BadCredentialsException("API Key is inactive");
        }

        if (apiKeyEntity.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new BadCredentialsException("API Key has expired");
        }

        return new ApiKeyAuthToken(apiKey, apiKeyEntity.getAssociatedUser(), AuthorityUtils.NO_AUTHORITIES);
    }
}
