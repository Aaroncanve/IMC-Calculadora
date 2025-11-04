package com.example.Evidencia.repo;

import com.example.Evidencia.model.ImcRegistro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ImcRegistroRepository extends JpaRepository<ImcRegistro, Long> {
    List<ImcRegistro> findByUsuarioOrderByFechaHoraDesc(String usuario);
}
