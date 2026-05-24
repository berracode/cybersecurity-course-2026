package com.security.hashing.security;

import java.util.HashMap;
import java.util.Map;

import com.security.hashing.filter.CorsFilter;
import com.security.hashing.filter.TurnstileFilter;
import com.security.hashing.service.TurnstileService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.channel.ChannelProcessingFilter;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final TurnstileService turnstileService;
    private final UserDetailsService userDetailsService;
    private final CorsFilter corsFilter;

    private final AuthenticationFailureHandler failureHandler;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .addFilterBefore(new TurnstileFilter(turnstileService),
                                 UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll()
                        // Permitimos el acceso público al login, registro y assets
                        .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()
                        // El index "/" y las actividades ahora requerirán estar autenticado
                        .anyRequest().authenticated()
                )
                // Habilitamos de nuevo el formulario de inicio de sesión
                .formLogin(form -> form
                        .loginPage("/login") // Si tienes una vista personalizada, si no, borra esta línea para usar la por defecto
                        .defaultSuccessUrl("/ping", true) // Redirige al index ("/") tras un login exitoso
                        .permitAll()
                )
                // Configuración del Logout para limpiar sesión correctamente
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .userDetailsService(userDetailsService)
                .csrf(csrf -> csrf.disable())
                .headers(headers -> headers
                        .frameOptions(frameOptions -> frameOptions.sameOrigin())
                )
                .addFilterBefore(corsFilter, ChannelProcessingFilter.class);

        return http.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        String idForEncode = "argon2";

        Map<String, PasswordEncoder> encoders = new HashMap<>();
        encoders.put("argon2",
                     new Argon2PasswordEncoder(16, 32, 1, 19456, 2)
        );

        return new DelegatingPasswordEncoder(idForEncode, encoders);
    }
}
