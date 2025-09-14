package jp.gr.java_conf.stardiopside.jnotes.backend.converter;

import jp.gr.java_conf.stardiopside.jnotes.backend.data.entity.User;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class UserToUserDtoConverter implements Converter<User, UserDto> {

    @Override
    public UserDto convert(User source) {
        var pattern = Pattern.compile("^ROLE_");
        return UserDto.builder()
                .id(source.getId())
                .username(source.getUsername())
                .password(source.getPassword())
                .rawPassword("")
                .enabled(source.isEnabled())
                .createdAt(source.getCreatedAt())
                .createdBy(source.getCreatedBy())
                .updatedAt(source.getUpdatedAt())
                .updatedBy(source.getUpdatedBy())
                .version(source.getVersion())
                .roles(source.getAuthorities()
                        .stream()
                        .map(a -> pattern.matcher(a.getAuthority()).replaceFirst(""))
                        .toList())
                .build();
    }
}
