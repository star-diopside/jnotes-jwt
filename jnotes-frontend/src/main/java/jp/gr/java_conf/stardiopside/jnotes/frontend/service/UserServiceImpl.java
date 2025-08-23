package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public List<UserDto> list() {
        throw new UnsupportedOperationException();
    }

    @Override
    public UserDto find(Long id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public UserDto create(UserDto user) {
        throw new UnsupportedOperationException();
    }

    @Override
    public UserDto update(UserDto user) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void delete(UserDto user) {
        throw new UnsupportedOperationException();
    }
}
