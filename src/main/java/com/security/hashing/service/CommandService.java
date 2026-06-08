package com.security.hashing.service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CommandService {

    /**
     * Ejecuta un comando ping hacia una IP de manera segura.
     * @param ip Dirección IPv4 previamente validada.
     * @return El resultado de la consola como cadena de texto.
     */
    public String ejecutarPingSeguro(String ip) {
        StringBuilder resultado = new StringBuilder();

        try {
            List<String> comandos = new ArrayList<>();
            comandos.add("ping");

            boolean windows = System.getProperty("os.name").toLowerCase().contains("win");

            if (windows) {
                comandos.add("-n");
            } else {
                comandos.add("-c");
            }
            comandos.add("3");
            comandos.add(ip);

            ProcessBuilder pb = new ProcessBuilder(comandos);
            pb.redirectErrorStream(true);
            Process proceso = pb.start();

            try (BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = lector.readLine()) != null) {
                    resultado.append(linea).append("\n");
                }
            }

            proceso.waitFor();

        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            resultado.append("Error interno al procesar el diagnóstico de red.");
        }

        return resultado.toString();
    }

    /**
     * VERCION INSEGURA
     * Vulnerable a Command Injection.
     */
    public String ejecutarPingInseguro(String ip) {
        StringBuilder resultado = new StringBuilder();
        log.info("Ejecutando comando inseguro: {}", ip);

        try {

            boolean windows = System.getProperty("os.name").toLowerCase().contains("win");

            String[] comandoCompleto;

            if (windows) {
                comandoCompleto =  new String[]{
                        "cmd.exe",
                        "/c",
                        "ping -n 3 " + ip
                };
            } else {
                comandoCompleto =  new String[]{
                        "/bin/sh",
                        "-c",
                        "ping -c 3 " + ip
                };
            }

            Process proceso = Runtime.getRuntime().exec(comandoCompleto);

            try (BufferedReader lector = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = lector.readLine()) != null) {
                    resultado.append(linea).append("\n");
                }
            }

            proceso.waitFor();

        } catch (Exception e) {
            log.error("Error: {}", e.getMessage(), e);
            resultado.append("Error interno al procesar el diagnóstico de red.");
        }

        return resultado.toString();
    }
}
