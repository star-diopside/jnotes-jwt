package jp.gr.java_conf.stardiopside.jnotes.backend.web.controller;

import jp.gr.java_conf.stardiopside.jnotes.backend.service.JwtTokenService;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.AuthenticationToken;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/authentication")
@RequiredArgsConstructor
public class AuthenticationController {

    private final JwtTokenService jwtTokenService;

    @PostMapping
    public AuthenticationToken authenticate(Authentication authentication) {
        var userDetails = (UserDetails) authentication.getPrincipal();
        return new AuthenticationToken(jwtTokenService.encode(authentication),
                userDetails.getUsername(), userDetails.getPassword(),
                userDetails.isEnabled(), true, true, true,
                userDetails.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList());
    }
}
