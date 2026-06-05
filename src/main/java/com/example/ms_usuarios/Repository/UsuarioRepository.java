package com.example.ms_usuarios.Repository;

import com.example.ms_usuarios.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail (String email);
}
