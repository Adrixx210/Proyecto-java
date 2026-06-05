package com.example.ms_usuarios.Controller;

import com.example.ms_usuarios.DTO.UsuarioResponse;
import com.example.ms_usuarios.DTO.UsuarioUpdateRequest;
import com.example.ms_usuarios.Entity.Usuario;
import com.example.ms_usuarios.Service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> getAll(){
        return ResponseEntity.ok(usuarioService.ListAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> obtenerUsuarioById(@PathVariable Integer id){
        return ResponseEntity.ok(usuarioService.obtenerUsuarioId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponse> actualizarUsuarioById(@PathVariable Integer id, @RequestBody UsuarioUpdateRequest usuario){
        Usuario usuarioActualizado = usuarioService.actualizarUsuario(id, usuario);

        UsuarioResponse response = new UsuarioResponse();
        response.setId((usuarioActualizado.getId()));
        response.setNombre(usuarioActualizado.getNombre());
        response.setEmail(usuarioActualizado.getEmail());
        response.setRol(usuario.getRol());

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public String eliminarUsuarioById(@PathVariable Integer id){

        boolean eliminado = usuarioService.EliminarByid(id);

        if(eliminado){
            return "usuario eliminado";
        }

        return "usuario no encontrado";
    }

}
