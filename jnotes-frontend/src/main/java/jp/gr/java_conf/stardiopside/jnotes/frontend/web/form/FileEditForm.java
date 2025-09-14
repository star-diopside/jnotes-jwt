package jp.gr.java_conf.stardiopside.jnotes.frontend.web.form;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class FileEditForm {

    private @Nullable MultipartFile file;

    private Long id;

    private String fileName;

    private String updateFileName;

    private @Nullable String contentType;

    private Integer length;

    private String hashValue;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdAt;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime updatedAt;

    private Integer fileInfoVersion;

    private Integer fileDataVersion;

    public FileEditForm(FileDto file) {
        id = file.getId();
        fileName = file.getFileName();
        contentType = file.getContentType();
        length = file.getLength();
        hashValue = file.getHashValue();
        createdAt = file.getCreatedAt();
        updatedAt = file.getUpdatedAt();
        fileInfoVersion = file.getVersion();
    }

    public FileDto toFileDto() {
        return FileDto.builder()
                .id(id)
                .fileName(updateFileName)
                .contentType(contentType)
                .length(length)
                .hashValue(hashValue)
                .createdAt(createdAt)
                .updatedAt(updatedAt)
                .version(fileInfoVersion)
                .build();
    }
}
