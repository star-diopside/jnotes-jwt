package jp.gr.java_conf.stardiopside.jnotes.frontend.restservice;

import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;
import org.springframework.web.service.annotation.PutExchange;

import java.util.List;

@HttpExchange("/files")
public interface FileRestService {

    @GetExchange
    List<FileDto> index();

    @GetExchange("/{id}")
    FileDto show(@PathVariable Long id);

    @PostExchange
    FileDto save(@RequestBody FileDto file);

    @PutExchange
    FileDto update(@RequestBody FileDto file);

    @DeleteExchange
    void delete(@RequestBody FileDto file);

}
