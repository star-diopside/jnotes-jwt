package jp.gr.java_conf.stardiopside.jnotes.frontend.restservice;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;

@HttpExchange("/users")
public interface UserRestService {

    @GetExchange
    List<UserDto> index();

    @GetExchange("/{id}")
    UserDto show(@PathVariable Long id);

    @PostExchange
    UserDto save(@RequestBody UserDto user);

    @PutExchange
    UserDto update(@RequestBody UserDto user);

    @DeleteExchange
    void delete(@RequestBody UserDto user);

}
