    package com.example.ms_usuarios.Entity;
    
    import jakarta.persistence.*;
    import jakarta.validation.constraints.Email;
    import jakarta.validation.constraints.NotBlank;
    import lombok.AllArgsConstructor;
    import lombok.Builder;
    import lombok.Data;
    import lombok.NoArgsConstructor;
    
    @Data
    @Entity
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Table(name = "usuarios")
    
    public class Usuario {
    
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;
    
        @NotBlank
        @Column(name = "nombre", nullable = false,length = 100)
        private String nombre;
    
        @NotBlank
        @Email
        @Column(name = "email", nullable = false,unique = true, length = 200)
        private String email;
    
        @NotBlank
        @Column(nullable = false)
        private String password;
    
        @NotBlank
        @Column(name = "rol", nullable = false,length = 50)
        private String rol;
    
        
    }
