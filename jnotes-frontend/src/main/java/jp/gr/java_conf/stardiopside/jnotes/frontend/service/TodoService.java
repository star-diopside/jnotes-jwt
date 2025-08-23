package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.ItemNodeDto;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.TodoDto;

import java.util.List;
import java.util.OptionalLong;

public interface TodoService {

    List<TodoDto> list();

    ItemNodeDto<?, OptionalLong> findAround(Long id);

    ItemNodeDto<TodoDto, OptionalLong> findWithAround(Long id);

    TodoDto save(TodoDto todo);

    TodoDto update(TodoDto todo);

    void delete(TodoDto todo);

}
