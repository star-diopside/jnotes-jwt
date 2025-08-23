package jp.gr.java_conf.stardiopside.jnotes.frontend.web.security;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.AuthenticationToken;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

@RequiredArgsConstructor
public class JwtClientAuthenticationProvider implements AuthenticationProvider {

    private final RestClient restClient;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        var response = restClient.post()
                .uri("/authentication")
                .headers(headers -> headers.setBasicAuth(
                        authentication.getPrincipal().toString(),
                        authentication.getCredentials().toString(),
                        StandardCharsets.UTF_8))
                .retrieve();

        var authToken = Objects.requireNonNull(response.body(AuthenticationToken.class));
        var authorities = authToken.authorities().stream()
                .map(SimpleGrantedAuthority::new).toList();

        return JwtAuthenticationToken.authenticated(
                authToken.token(),
                new User(authToken.username(), "", authToken.enabled(),
                        authToken.accountNonExpired(), authToken.credentialsNonExpired(),
                        authToken.accountNonLocked(), authorities),
                authToken.password(),
                authorities);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
