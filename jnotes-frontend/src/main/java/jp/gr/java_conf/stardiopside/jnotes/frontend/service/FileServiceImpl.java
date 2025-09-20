package jp.gr.java_conf.stardiopside.jnotes.frontend.service;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;
import jp.gr.java_conf.stardiopside.jnotes.frontend.restservice.FileRestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileRestService fileRestService;

    @Override
    public List<FileDto> list() {
        return fileRestService.index();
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
