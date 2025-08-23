package jp.gr.java_conf.stardiopside.jnotes.frontend.config;

import jp.gr.java_conf.stardiopside.jnotes.frontend.web.security.JwtClientAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestClient;

@Configuration
public class WebSecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/css/**").permitAll()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/authentication/create")
                        .loginProcessingUrl("/login")
                        .permitAll())
                .build();
    }

    @Bean
    AuthenticationProvider authenticationProvider(RestClient restClient) {
        return new JwtClientAuthenticationProvider(restClient);
    }
}
