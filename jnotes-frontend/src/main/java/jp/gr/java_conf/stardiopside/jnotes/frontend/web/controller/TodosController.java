package jp.gr.java_conf.stardiopside.jnotes.frontend.web.controller;

import jakarta.validation.Valid;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.ItemNodeDto;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.TodoDto;
import jp.gr.java_conf.stardiopside.jnotes.frontend.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;
import java.util.OptionalLong;
import java.util.function.Function;

@Controller
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodosController {

    private final TodoService todoService;
    private final MessageSourceAccessor messages;

    @GetMapping
    public ModelAndView index() {
        return new ModelAndView("todos/index")
                .addObject("todos", todoService.list());
    }

    @GetMapping("/{id}")
    public ModelAndView show(@PathVariable Long id) {
        return show(id, "todos/show");
    }

    @GetMapping("/create")
    public ModelAndView create() {
        return new ModelAndView("todos/create")
                .addObject("todo", new TodoDto());
    }

    @PostMapping
    public ModelAndView save(@Valid @ModelAttribute TodoDto todo, BindingResult bindingResult,
                             RedirectAttributes redirectAttributes, Locale locale) {
        return save(todo, bindingResult, todoService::save, redirectAttributes, locale,
                "todos/create", "messages.success-create");
    }

    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable Long id) {
        return show(id, "todos/edit");
    }

    @PutMapping("/{id}")
    public ModelAndView update(@Valid @ModelAttribute TodoDto todo, BindingResult bindingResult,
                               RedirectAttributes redirectAttributes, Locale locale) {
        return save(todo, bindingResult, todoService::update, redirectAttributes, locale,
                "todos/edit", "messages.success-update");
    }

    @DeleteMapping("/{id}")
    public String delete(@ModelAttribute TodoDto todo, RedirectAttributes redirectAttributes, Locale locale) {
        todoService.delete(todo);
        redirectAttributes.addFlashAttribute("success",
                messages.getMessage("messages.success-delete", locale));
        return "redirect:/todos";
    }

    private ModelAndView show(Long id, String viewName) {
        var node = todoService.findWithAround(id);
        return new ModelAndView(viewName)
                .addObject("todo", node.getItem())
                .addObject("prev", node.getPrev())
                .addObject("next", node.getNext());
    }

    private ModelAndView save(TodoDto todo, BindingResult bindingResult,
                              Function<TodoDto, TodoDto> saveFunction,
                              RedirectAttributes redirectAttributes, Locale locale,
                              String errorViewName, String successMessage) {
        if (bindingResult.hasErrors()) {
            ItemNodeDto<?, OptionalLong> node = todo.getId() == null
                    ? ItemNodeDto.<Void, OptionalLong>builder().prev(OptionalLong.empty()).next(OptionalLong.empty()).build()
                    : todoService.findAround(todo.getId());
            return new ModelAndView(errorViewName)
                    .addObject("todo", todo)
                    .addObject("prev", node.getPrev())
                    .addObject("next", node.getNext());
        }

        todo = saveFunction.apply(todo);
        redirectAttributes.addFlashAttribute("success",
                messages.getMessage(successMessage, locale));
        return new ModelAndView("redirect:/todos/{id}")
                .addObject("id", todo.getId());
    }
}
