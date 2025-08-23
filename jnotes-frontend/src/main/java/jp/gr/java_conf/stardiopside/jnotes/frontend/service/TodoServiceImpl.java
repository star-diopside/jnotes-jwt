package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.ItemNodeDto;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.TodoDto;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.TodoRestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.OptionalLong;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {

    private final TodoRestService todoRestService;

    @Override
    public List<TodoDto> list() {
        return todoRestService.index();
    }

    @Override
    public ItemNodeDto<?, OptionalLong> findAround(Long id) {
        return todoRestService.show(id, true);
    }

    @Override
    public ItemNodeDto<TodoDto, OptionalLong> findWithAround(Long id) {
        return todoRestService.show(id);
    }

    @Override
    public TodoDto save(TodoDto todo) {
        return todoRestService.save(todo);
    }

    @Override
    public TodoDto update(TodoDto todo) {
        return todoRestService.update(todo.getId(), todo);
    }

    @Override
    public void delete(TodoDto todo) {
        todoRestService.delete(todo.getId(), todo);
    }
}
