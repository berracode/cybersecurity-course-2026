package com.security.hashing.controller;

import com.security.hashing.service.HashService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HashController {

    private final HashService hashService;

    public HashController(HashService hashService) {
        this.hashService = hashService;
    }

    @GetMapping("/hashing")
    public String hashing(Model model) {
        model.addAttribute("modulo", "hashing");
        return "hashing";
    }

    @PostMapping("/hash")
    public String procesarHash(@RequestParam("texto") String texto, Model model) {
        model.addAttribute("modulo", "hashing");

        String hashSeguro = hashService.generarHashSeguro(texto);
        String hashInseguro = hashService.generarHashInseguro(texto);

        model.addAttribute("original", texto);
        model.addAttribute("seguro", hashSeguro);
        model.addAttribute("inseguro", hashInseguro);

        return "hashing";
    }
}