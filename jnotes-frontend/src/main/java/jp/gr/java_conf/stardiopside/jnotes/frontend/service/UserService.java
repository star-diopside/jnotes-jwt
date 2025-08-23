package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> list();

    UserDto find(Long id);

    UserDto create(UserDto user);

    UserDto update(UserDto user);

    void delete(UserDto user);

}
