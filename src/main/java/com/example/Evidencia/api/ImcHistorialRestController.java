package com.example.Evidencia.api;

import com.example.Evidencia.model.ImcRegistro;
import com.example.Evidencia.repo.ImcRegistroRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historial")
public class ImcHistorialRestController {

    private final ImcRegistroRepository repo;

    public ImcHistorialRestController(ImcRegistroRepository repo) {
        this.repo = repo;
    }

    // Devuelve el historial del usuario en sesión
    @GetMapping
    public List<ImcRegistro> miHistorial(HttpSession session) {
        Object u = session.getAttribute("usuario");
        if (u == null) {
            return List.of(); // sin sesión -> lista vacía
        }
        return repo.findByUsuarioOrderByFechaHoraDesc(u.toString());
    }
}
