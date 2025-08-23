package jp.gr.java_conf.stardiopside.jnotes.backend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Duration;

@ConfigurationProperties("app")
public record ApplicationProperties(@DefaultValue Jwt jwt) {

    public record Jwt(RSAPublicKey publicKey,
                      RSAPrivateKey privateKey,
                      String issuer,
                      Duration expiryPeriod) {
    }
}
