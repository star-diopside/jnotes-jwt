package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import lombok.Builder;
import lombok.Data;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class UserDto {

    private Long id;

    private String username;

    private String password;

    private String rawPassword;

    private boolean enabled;

    private LocalDateTime createdAt;

    private @Nullable String createdBy;

    private LocalDateTime updatedAt;

    private @Nullable String updatedBy;

    private Integer version;

    private List<String> authorities;

}
