package com.security.hashing.service;

import java.security.MessageDigest;
import java.util.HexFormat;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class HashService {

    /**
     * Genera un hash seguro usando Argon2id.
     * Parámetros configurados:
     * - Salt length: 16 bytes
     * - Hash length: 32 bytes
     * - Parallelism: 1
     * - Memory: 19456 KiB (Equivalente a 19 MiB)
     * - Iterations: 2
     */
    public String generarHashSeguro(String texto) {
        Argon2PasswordEncoder argon2 = new Argon2PasswordEncoder(16, 32, 1, 19456, 2);
        return argon2.encode(texto);
    }

    /**
     * Genera un hash iseguro usando MD5
     */
    public String generarHashInseguro(String texto) {
        try {
            var md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(texto.getBytes());
            return HexFormat.of().formatHex(digest);
        } catch (Exception e) {
            return "Error en hashing";
        }
    }
}
