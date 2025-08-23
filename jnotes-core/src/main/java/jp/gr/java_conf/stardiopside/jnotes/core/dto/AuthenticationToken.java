package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import java.util.Collection;

public record AuthenticationToken(
        String token,
        String username,
        String password,
        boolean enabled,
        boolean accountNonExpired,
        boolean credentialsNonExpired,
        boolean accountNonLocked,
        Collection<String> authorities) {
}
