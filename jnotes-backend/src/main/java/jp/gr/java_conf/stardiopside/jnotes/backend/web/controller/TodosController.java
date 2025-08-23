package jp.gr.java_conf.stardiopside.jnotes.backend.web.controller;

import jp.gr.java_conf.stardiopside.jnotes.backend.data.entity.Todo;
import jp.gr.java_conf.stardiopside.jnotes.backend.service.TodoService;
import jp.gr.java_conf.stardiopside.jnotes.backend.value.Around;
import jp.gr.java_conf.stardiopside.jnotes.backend.value.Node;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.ItemNodeDto;
import jp.gr.java_conf.stardiopside.jnotes.core.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodosController {

    private final TodoService todoService;

    @GetMapping
    public List<Todo> index() {
        return todoService.list();
    }

    @GetMapping("/{id}")
    public ItemNodeDto<Todo, OptionalLong> show(@PathVariable Long id,
                                                @RequestParam(defaultValue = "false") boolean noneItem) {
        if (noneItem) {
            Around<OptionalLong> around = todoService.findAround(id);
            return ItemNodeDto.<Todo, OptionalLong>builder()
                    .prev(around.prev())
                    .next(around.next())
                    .build();
        } else {
            Node<Optional<Todo>, OptionalLong> node = todoService.findWithAround(id);
            return node.item()
                    .map(todo -> ItemNodeDto.<Todo, OptionalLong>builder()
                            .item(todo)
                            .prev(node.prev())
                            .next(node.next())
                            .build())
                    .orElseThrow(ResourceNotFoundException::new);
        }
    }

    @PostMapping
    public Todo save(@RequestBody Todo todo) {
        return todoService.save(todo);
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable Long id, @RequestBody Todo todo) {
        todo.setId(id);
        return todoService.save(todo);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, @RequestBody Todo todo) {
        todo.setId(id);
        todoService.delete(todo);
    }
}
