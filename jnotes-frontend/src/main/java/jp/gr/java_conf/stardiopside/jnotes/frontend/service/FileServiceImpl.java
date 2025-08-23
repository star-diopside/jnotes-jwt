package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FileServiceImpl implements FileService {

    @Override
    public List<FileDto> list() {
        throw new UnsupportedOperationException();
    }

    @Override
    public FileDto find(Long id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public FileDto create(FileDto file) {
        throw new UnsupportedOperationException();
    }

    @Override
    public FileDto update(FileDto file) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void delete(FileDto file) {
        throw new UnsupportedOperationException();
    }
}
