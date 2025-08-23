package jp.gr.java_conf.stardiopside.jnotes.backend.service;

import org.springframework.security.core.Authentication;

public interface JwtTokenService {

    String encode(Authentication authentication);

}
