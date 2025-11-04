package com.example.Evidencia.auth;

import com.example.Evidencia.auth.dto.RegisterRequest;
import com.example.Evidencia.user.AppUser;
import com.example.Evidencia.user.AppUserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    private final AuthService authService;
    private final AppUserRepository userRepository;

    public AuthController(AuthService authService, AppUserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    // ----- Registro -----
    @GetMapping("/register")
    public String mostrarRegistro(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register";
    }

    @PostMapping("/registrarUsuario")
    public String registrarUsuario(@ModelAttribute("registerRequest") RegisterRequest request, Model model) {
        String resultado = authService.registrarUsuario(request);
        if (resultado.contains("existe") || resultado.contains("edad") || resultado.contains("estatura")) {
            model.addAttribute("error", resultado);
            model.addAttribute("registerRequest", request);
            return "register";
        }
        model.addAttribute("msg", resultado);
        return "login";
    }

    // ----- Login -----
    @GetMapping("/login")
    public String mostrarLogin(@RequestParam(value = "msg", required = false) String msg, Model model) {
        if (msg != null) model.addAttribute("msg", msg);
        return "login";
    }

    @PostMapping("/iniciarSesion")
    public String iniciarSesion(@RequestParam String username,
                                @RequestParam String password,
                                Model model,
                                HttpSession session) {

        AppUser usuario = userRepository.findByUsername(username);
        if (usuario == null || !usuario.getPassword().equals(password)) {
            model.addAttribute("error", "Usuario o contraseña incorrectos");
            return "login";
        }

        // Guardamos algo sencillo en sesión (usuario logueado)
        session.setAttribute("usuario", username);
        model.addAttribute("msg", "Bienvenido " + usuario.getNombreCompleto() + "!");
        return "index";
    }

    // ----- Logout -----
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?msg=Sesión%20cerrada%20correctamente";
    }
}
