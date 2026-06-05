    package com.example.ms_usuarios.Service;

    import com.example.ms_usuarios.DTO.AuthResponse;
    import com.example.ms_usuarios.DTO.LoginRequest;
    import com.example.ms_usuarios.DTO.RegistroRequest;
    import com.example.ms_usuarios.Entity.Usuario;
    import com.example.ms_usuarios.Repository.UsuarioRepository;
    import com.example.ms_usuarios.Security.JwtService;
    import lombok.RequiredArgsConstructor;
    import org.springframework.security.crypto.password.PasswordEncoder;
    import org.springframework.stereotype.Service;

    @Service
    @RequiredArgsConstructor
    public class AuthService {

        private final UsuarioRepository usuarioRepository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;

        public AuthResponse registrar(RegistroRequest request){

            if(usuarioRepository.existsByEmail(request.getEmail())){
                throw new RuntimeException("el correo ya esta registrado");
            }

            Usuario usuario = Usuario.builder()
                    .nombre(request.getNombre())
                    .email(request.getEmail())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .rol(request.getRol())
                    .build();
            usuarioRepository.save(usuario);

            String token = jwtService.generarToken(usuario.getEmail());

            return new AuthResponse(token);
        }


        public AuthResponse login(LoginRequest request){

            Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                    .orElseThrow(()-> new RuntimeException("usuario no encontrado"));

            boolean passwordCorrecta = passwordEncoder.matches(
                    request.getPassword(),
                    usuario.getPassword()
            );

            if(!passwordCorrecta){
                throw new RuntimeException("contraseña incorrecta");
            }

            String token = jwtService.generarToken(usuario.getEmail());

            return new AuthResponse(token);
        }


    }
