package com.security.hashing.controller;


import com.security.hashing.service.CommandService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Validated // Permite validar parámetros individuales de tipo @RequestParam
public class PingController {

    private final CommandService commandService;

    // Inyección de dependencias por constructor
    public PingController(CommandService commandService) {
        this.commandService = commandService;
    }

    @GetMapping("/")
    public String mostrarFormulario() {
        return "index";
    }

    @PostMapping("/ping")
    public String ejecutarPing(@RequestParam("ip") String ip, Model model) {

        // Delegamos la lógica pesada al servicio
        String resultadoPing = commandService.ejecutarPingSeguro(ip);

        model.addAttribute("resultado", resultadoPing);
        model.addAttribute("ipIngresada", ip);
        return "index";
    }
}
