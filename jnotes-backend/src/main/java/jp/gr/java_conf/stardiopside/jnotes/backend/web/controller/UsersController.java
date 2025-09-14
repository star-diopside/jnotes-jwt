package jp.gr.java_conf.stardiopside.jnotes.backend.web.controller;

import jp.gr.java_conf.stardiopside.jnotes.backend.converter.UserToUserDtoConverter;
import jp.gr.java_conf.stardiopside.jnotes.backend.data.entity.User;
import jp.gr.java_conf.stardiopside.jnotes.backend.service.UserService;
import jp.gr.java_conf.stardiopside.jnotes.backend.value.UserData;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import jp.gr.java_conf.stardiopside.jnotes.core.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {

    private final UserService userService;
    private final UserToUserDtoConverter userToUserDtoConverter;

    @GetMapping
    public List<UserDto> index() {
        return userService.list().stream()
                .map(userToUserDtoConverter::convert)
                .toList();
    }

    @GetMapping("/{id}")
    public UserDto show(@PathVariable Long id) {
        return userService.find(id)
                .map(userToUserDtoConverter::convert)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @PostMapping
    public UserDto save(@RequestBody UserDto user) {
        return userToUserDtoConverter.convert(
                userService.create(
                        user.getUsername(),
                        user.getRawPassword(),
                        user.isEnabled(),
                        user.getRoles().toArray(String[]::new)));
    }

    @PutMapping
    public UserDto update(@RequestBody UserDto user) {
        return userService.update(new UserData(
                        user.getId(),
                        user.getUsername(),
                        user.getRawPassword(),
                        user.isEnabled(),
                        user.getVersion(),
                        user.getRoles()))
                .map(userToUserDtoConverter::convert)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @DeleteMapping
    public void delete(@RequestBody UserDto user) {
        userService.delete(User.builder()
                .id(user.getId())
                .version(user.getVersion())
                .build());
    }
}
