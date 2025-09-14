package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@ToString(exclude = {"password", "rawPassword"})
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

    private List<String> roles;

}
