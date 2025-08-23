package jp.gr.java_conf.stardiopside.jnotes.backend.service;

import jp.gr.java_conf.stardiopside.jnotes.backend.config.ApplicationProperties;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class JwtTokenServiceImpl implements JwtTokenService {

    private final JwtEncoder jwtEncoder;
    private final ApplicationProperties properties;

    public JwtTokenServiceImpl(JwtEncoder jwtEncoder, ApplicationProperties properties) {
        this.jwtEncoder = jwtEncoder;
        this.properties = properties;
    }

    @Override
    public String encode(Authentication authentication) {
        var now = Instant.now();
        var pattern = Pattern.compile("^ROLE_");
        String scope = authentication.getAuthorities().stream()
                .map(a -> pattern.matcher(a.getAuthority()).replaceFirst(""))
                .collect(Collectors.joining(" "));
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(properties.jwt().issuer())
                .issuedAt(now)
                .expiresAt(now.plus(properties.jwt().expiryPeriod()))
                .subject(authentication.getName())
                .claim("scope", scope)
                .build();
        return jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }
}
