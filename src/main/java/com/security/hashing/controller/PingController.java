package com.security.hashing.controller;


import com.security.hashing.service.CommandService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
@Validated
public class PingController {

    private final CommandService commandService;

    public PingController(CommandService commandService) {
        this.commandService = commandService;
    }

    @GetMapping("/ping")
    public String mostrarPing(Model model) {
        model.addAttribute("modulo", "ping");
        return "ping";
    }

    @GetMapping("/ping-insecure")
    public String mostrarPingInsecure(Model model) {
        model.addAttribute("modulo", "ping-insecure");
        return "ping-insecure";
    }

    @PostMapping("/ping")
    public String ejecutarPing(@RequestParam("ip") String ip, Model model) {
        model.addAttribute("modulo", "ping");

        String resultadoPing = commandService.ejecutarPingSeguro(ip);

        model.addAttribute("resultado", resultadoPing);
        model.addAttribute("ipIngresada", ip);
        return "ping";
    }

    // --- VERSIÓN INSEGURA (Para pruebas de inyección) ---

    @PostMapping("/ping-insecure")
    public String ejecutarPingInseguro(@RequestParam("ip") String ip, Model model) {
        // Mantenemos el módulo "ping" para no romper el foco visual del sidebar
        model.addAttribute("modulo", "ping-insecure");

        // Invoca el método vulnerable que concatena con "cmd.exe /c"
        String resultadoPing = commandService.ejecutarPingInseguro(ip);

        model.addAttribute("resultado", resultadoPing);
        model.addAttribute("ipIngresada", ip);

        // Retorna la misma vista para ver el resultado de la inyección en la "consola"
        return "ping-insecure";
    }
}