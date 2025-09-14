package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.UserRestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRestService userRestService;

    @Override
    public List<UserDto> list() {
        return userRestService.index();
    }

    @Override
    public UserDto find(Long id) {
        return userRestService.show(id);
    }

    @Override
    public UserDto save(UserDto user) {
        return userRestService.save(user);
    }

    @Override
    public UserDto update(UserDto user) {
        return userRestService.update(user);
    }

    @Override
    public void delete(UserDto user) {
        userRestService.delete(user);
    }
}
