package com.example.ms_usuarios.Service;

import com.example.ms_usuarios.DTO.UsuarioResponse;
import com.example.ms_usuarios.DTO.UsuarioUpdateRequest;
import com.example.ms_usuarios.Entity.Usuario;
import com.example.ms_usuarios.Repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public List<UsuarioResponse> ListAll(){
        return usuarioRepository.findAll()
                .stream()
                .map(usuario -> {
                    UsuarioResponse usuariodto = new UsuarioResponse();
                    usuariodto.setId(usuario.getId());
                    usuariodto.setNombre(usuario.getNombre());
                    usuariodto.setEmail(usuario.getEmail());
                    usuariodto.setRol(usuario.getRol());
                    return usuariodto;
                })
                .toList();
    }

    public UsuarioResponse obtenerUsuarioId(Integer id){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("usuario no encontrado"));

        UsuarioResponse response = new UsuarioResponse();
        response.setId(usuario.getId());
        response.setNombre(usuario.getNombre());
        response.setEmail(usuario.getEmail());
        response.setRol(usuario.getRol());

        return response;


    }

    private Usuario obtenerEntityById(Integer id){
        return usuarioRepository.findById(id)
                .orElseThrow(()->new RuntimeException("usuario no encontrado"));
    }

    public Usuario actualizarUsuario(Integer id, UsuarioUpdateRequest usuarioActualizado){
        Usuario usuario = obtenerEntityById(id);

        usuario.setNombre(usuarioActualizado.getNombre());
        usuario.setEmail(usuarioActualizado.getEmail());
        usuario.setRol(usuarioActualizado.getRol());

        return usuarioRepository.save(usuario);
    }

    public boolean EliminarByid(Integer id){
        if(usuarioRepository.existsById(id)){
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
