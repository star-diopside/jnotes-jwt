package jp.gr.java_conf.stardiopside.jnotes.frontend.web.controller;

import jakarta.validation.Valid;
import jp.gr.java_conf.stardiopside.jnotes.core.dto.FileDto;
import jp.gr.java_conf.stardiopside.jnotes.frontend.service.FileService;
import jp.gr.java_conf.stardiopside.jnotes.frontend.web.form.FileCreateForm;
import jp.gr.java_conf.stardiopside.jnotes.frontend.web.form.FileEditForm;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.core.io.Resource;
import org.springframework.http.InvalidMediaTypeException;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Locale;

@Controller
@RequestMapping("/files")
@RequiredArgsConstructor
@Slf4j
public class FilesController {

    private final FileService fileService;
    private final MessageSourceAccessor messages;

    @GetMapping
    public ModelAndView index() {
        return new ModelAndView("files/index")
                .addObject("files", fileService.list());
    }

    @GetMapping("/{id}")
    public ModelAndView show(@PathVariable Long id) {
        throw new UnsupportedOperationException();
    }

    @GetMapping("/{id}/data")
    public ResponseEntity<? extends Resource> download(@PathVariable Long id, @RequestParam @Nullable String type) {
        throw new UnsupportedOperationException();
    }

    @GetMapping("/create")
    public ModelAndView create() {
        return new ModelAndView("files/create")
                .addObject("form", new FileCreateForm());
    }

    @PostMapping
    public ModelAndView save(@Valid @ModelAttribute FileCreateForm form, BindingResult bindingResult,
                             RedirectAttributes redirectAttributes, Locale locale) {
        throw new UnsupportedOperationException();
    }

    @GetMapping("/{id}/edit")
    public ModelAndView edit(@PathVariable Long id) {
        throw new UnsupportedOperationException();
    }

    @PutMapping("/{id}")
    public ModelAndView update(@Valid @ModelAttribute FileEditForm form, BindingResult bindingResult,
                               RedirectAttributes redirectAttributes, Locale locale) {
        throw new UnsupportedOperationException();
    }

    @DeleteMapping("/{id}")
    public String delete(@ModelAttribute FileDto file, RedirectAttributes redirectAttributes, Locale locale) {
        fileService.delete(file);
        redirectAttributes.addFlashAttribute("success",
                messages.getMessage("messages.success-delete", locale));
        return "redirect:/files";
    }

    private static MediaType parseMediaType(@Nullable String mediaType) {
        try {
            return StringUtils.isEmpty(mediaType)
                    ? MediaType.APPLICATION_OCTET_STREAM
                    : MediaType.parseMediaType(mediaType);
        } catch (InvalidMediaTypeException e) {
            log.atDebug().setCause(e).log(e::getMessage);
            return MediaType.APPLICATION_OCTET_STREAM;
        }
    }
}
