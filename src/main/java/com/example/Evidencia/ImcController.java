package com.example.Evidencia;

import com.example.Evidencia.model.ImcRegistro;
import com.example.Evidencia.repo.ImcRegistroRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
public class ImcController {

    private final ImcRegistroRepository repo;

    // SIN Lombok: inyección por constructor
    public ImcController(ImcRegistroRepository repo) {
        this.repo = repo;
    }

    // Mostrar el formulario SOLO si hay sesión
    @GetMapping("/")
    public String form(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login?msg=Debes%20iniciar%20sesión%20para%20usar%20la%20calculadora";
        }
        // opcional: para saludo en index.html -> [[${usuario}]]
        model.addAttribute("usuario", session.getAttribute("usuario"));
        return "index"; // templates/index.html
    }

    // Calcular IMC SOLO si hay sesión y GUARDAR en BD
    @PostMapping("/calcular")
    public String calcular(@RequestParam double peso,
                           @RequestParam double estatura,
                           Model model,
                           HttpSession session) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/login?msg=Debes%20iniciar%20sesión%20para%20calcular%20tu%20IMC";
        }

        if (peso <= 0) {
            model.addAttribute("error", "La masa corporal debe ser mayor a 0.");
            return "index";
        }
        if (estatura < 1.0 || estatura > 2.5) {
            model.addAttribute("error", "La estatura debe estar entre 1.0 y 2.5 metros.");
            return "index";
        }

        double imc = peso / (estatura * estatura);
        double imcRedondeado = Math.round(imc * 100.0) / 100.0;

        String categoria = (imc < 18.5) ? "Bajo peso"
                         : (imc < 25)   ? "Normal"
                         : (imc < 30)   ? "Sobrepeso"
                         :                "Obesidad";

        // ===== NUEVO: Persistir registro en BD =====
        String usuario = session.getAttribute("usuario").toString();
        ImcRegistro registro = new ImcRegistro(
                usuario,
                peso,
                estatura,
                imcRedondeado,
                categoria,
                LocalDateTime.now()
        );
        repo.save(registro);
        // ===========================================

        // Datos actuales para la vista
        model.addAttribute("peso", peso);
        model.addAttribute("estatura", estatura);
        model.addAttribute("imc", imcRedondeado);
        model.addAttribute("categoria", categoria);

        return "resultado"; // mostrará el actual y (por JS) el histórico consumido por REST
    }
}
