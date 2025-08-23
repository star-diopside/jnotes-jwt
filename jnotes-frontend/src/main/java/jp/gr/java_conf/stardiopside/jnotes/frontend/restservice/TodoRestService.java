package jp.gr.java_conf.stardiopside.jnotes.frontend.restservice;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.ItemNodeDto;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.TodoDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;
import java.util.OptionalLong;

@HttpExchange("/todos")
public interface TodoRestService {

    @GetExchange
    List<TodoDto> index();

    @GetExchange("/{id}")
    ItemNodeDto<TodoDto, OptionalLong> show(@PathVariable Long id);

    @GetExchange("/{id}")
    ItemNodeDto<TodoDto, OptionalLong> show(@PathVariable Long id, @RequestParam boolean noneItem);

    @PostExchange
    TodoDto save(@RequestBody TodoDto todo);

    @PutExchange("/{id}")
    TodoDto update(@PathVariable Long id, @RequestBody TodoDto todo);

    @DeleteExchange("/{id}")
    void delete(@PathVariable Long id, @RequestBody TodoDto todo);

}
