package com.tomas.authentication.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tomas.authentication.model.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    Optional<Usuario>findByName(String name);
    
}
