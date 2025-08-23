package jp.gr.java_conf.stardiopside.jnotes.frontend.web.security;

import lombok.Getter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class JwtAuthenticationToken extends UsernamePasswordAuthenticationToken {

    @Getter
    private final String token;

    private JwtAuthenticationToken(String token, Object principal, Object credentials,
                                   Collection<? extends GrantedAuthority> authorities) {
        super(principal, credentials, authorities);
        this.token = token;
    }

    public static JwtAuthenticationToken authenticated(String token, Object principal, Object credentials,
                                                       Collection<? extends GrantedAuthority> authorities) {
        return new JwtAuthenticationToken(token, principal, credentials, authorities);
    }
}
