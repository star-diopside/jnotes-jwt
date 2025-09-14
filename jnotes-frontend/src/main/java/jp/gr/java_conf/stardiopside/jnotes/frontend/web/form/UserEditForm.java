package jp.gr.java_conf.stardiopside.jnotes.frontend.web.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.UserDto;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.Nullable;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Data
@NoArgsConstructor
@ToString(exclude = {"password", "confirmPassword"})
public class UserEditForm implements Serializable {

    @NotBlank
    private String username;

    @Size(min = 8)
    private String password;

    private String confirmPassword;

    @NotNull
    private Boolean enabled;

    @NotNull
    private List<UserRole> roles;

    private Long id;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private @Nullable Integer version;

    public UserEditForm(UserDto user) {
        id = user.getId();
        username = user.getUsername();
        enabled = user.isEnabled();
        createdAt = user.getCreatedAt();
        updatedAt = user.getUpdatedAt();
        version = user.getVersion();
        roles = user.getRoles().stream()
                .map(UserRole::valueOf)
                .toList();
    }

    public UserDto toUserDto() {
        return UserDto.builder()
                .id(id)
                .username(username)
                .rawPassword(password)
                .enabled(enabled)
                .version(Objects.requireNonNull(version))
                .roles(roles.stream().map(Enum::name).toList())
                .build();
    }
}
