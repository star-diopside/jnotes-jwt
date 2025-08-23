package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;

import java.util.List;

public interface FileService {

    List<FileDto> list();

    FileDto find(Long id);

    FileDto create(FileDto file);

    FileDto update(FileDto file);

    void delete(FileDto file);

}
