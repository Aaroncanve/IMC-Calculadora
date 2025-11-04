package com.example.Evidencia.auth;

import com.example.Evidencia.user.AppUser;
import com.example.Evidencia.user.AppUserRepository;
import com.example.Evidencia.auth.dto.RegisterRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AppUserRepository appUserRepository;

    public AuthService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public String registrarUsuario(RegisterRequest request) {

        // Verificar si el usuario ya existe
        AppUser existente = appUserRepository.findByUsername(request.getUsername());
        if (existente != null) {
            return "El usuario ya existe.";
        }

        // Validar edad y estatura
        if (request.getEdad() < 15) {
            return "La edad mínima permitida es de 15 años.";
        }
        if (request.getEstatura() < 1.0 || request.getEstatura() > 2.5) {
            return "La estatura debe estar entre 1.0 y 2.5 metros.";
        }

        // Crear nuevo usuario
        AppUser usuario = new AppUser();
        usuario.setNombreCompleto(request.getNombreCompleto());
        usuario.setEdad(request.getEdad());
        usuario.setSexo(request.getSexo());
        usuario.setEstatura(request.getEstatura());
        usuario.setUsername(request.getUsername());
        usuario.setPassword(request.getPassword());

        // Guardar en la base de datos
        appUserRepository.save(usuario);

        return "Usuario registrado exitosamente.";
    }
}
