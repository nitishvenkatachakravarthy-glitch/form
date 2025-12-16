package com.formproject.form.controller;

import com.formproject.form.model.UserMessage;
import com.formproject.form.repository.UserMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class UserMessageController {

    private final UserMessageRepository userMessageRepository;

    @GetMapping({"", "/", "/home"})
    public String showForm(Model model) {
        model.addAttribute("userMessage", new UserMessage());
        return "form";
    }

    @PostMapping("/submit")
    public String submitForm(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam String message,
                             Model model) {

        UserMessage newMessage = UserMessage.builder()
                .name(name)
                .email(email)
                .message(message)
                .build();

        userMessageRepository.save(newMessage);
        model.addAttribute("userMessage", newMessage);
        return "success";
    }
}
