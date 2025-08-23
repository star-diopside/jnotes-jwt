package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;

@Data
public class TodoDto {

    private Long id;

    @Size(max = 2048)
    private String text;

    private LocalDateTime createdAt;

    private @Nullable String createdBy;

    private LocalDateTime updatedAt;

    private @Nullable String updatedBy;

    private Integer version;

}
