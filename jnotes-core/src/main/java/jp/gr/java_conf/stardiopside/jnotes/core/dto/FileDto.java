package jp.gr.java_conf.stardiopside.jnotes.core.dto;

import lombok.Builder;
import lombok.Data;
import org.jspecify.annotations.Nullable;

import java.time.LocalDateTime;

@Data
@Builder
public class FileDto {

    private Long id;

    private String fileName;

    private @Nullable String contentType;

    private Integer length;

    private String hashValue;

    private LocalDateTime createdAt;

    private @Nullable String createdBy;

    private LocalDateTime updatedAt;

    private @Nullable String updatedBy;

    private Integer version;

}
