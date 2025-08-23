package jp.gr.java_conf.stardiopside.jnotes.frontend.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/authentication")
public class AuthenticationController {

    @GetMapping("/create")
    public String create() {
        return "authentication/create";
    }
}
