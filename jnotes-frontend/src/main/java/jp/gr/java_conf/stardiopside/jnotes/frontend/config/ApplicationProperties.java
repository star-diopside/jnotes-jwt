package jp.gr.java_conf.stardiopside.jnotes.frontend.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

@ConfigurationProperties("app")
public record ApplicationProperties(@DefaultValue Backend backend) {

    public record Backend(String baseUrl) {
    }
}
