package jp.gr.java_conf.stardiopside.jnotes.frontend.config;

import jp.gr.java_conf.stardiopside.jnotes.core.exception.ResourceNotFoundException;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.FileRestService;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.TodoRestService;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.UserRestService;
import jp.gr.java_conf.stardiopside.jnotes.frontend.web.security.AuthorizedHttpRequestInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class WebConfig {

    @Bean
    RestClient restClient(RestClient.Builder builder, ApplicationProperties properties) {
        return builder.baseUrl(properties.backend().baseUrl())
                .defaultStatusHandler(HttpStatus.NOT_FOUND::isSameCodeAs, (_, _) -> {
                    throw new ResourceNotFoundException();
                })
                .requestInitializer(authorizedHttpRequestInitializer())
                .build();
    }

    @Bean
    AuthorizedHttpRequestInitializer authorizedHttpRequestInitializer() {
        return new AuthorizedHttpRequestInitializer();
    }

    @Bean
    HttpServiceProxyFactory httpServiceProxyFactory(RestClient restClient) {
        return HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
    }

    @Bean
    FileRestService fileRestService(HttpServiceProxyFactory factory) {
        return factory.createClient(FileRestService.class);
    }

    @Bean
    TodoRestService todoRestService(HttpServiceProxyFactory factory) {
        return factory.createClient(TodoRestService.class);
    }

    @Bean
    UserRestService userRestService(HttpServiceProxyFactory factory) {
        return factory.createClient(UserRestService.class);
    }
}
