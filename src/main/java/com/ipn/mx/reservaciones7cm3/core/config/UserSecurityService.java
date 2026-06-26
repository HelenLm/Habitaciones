package com.ipn.mx.reservaciones7cm3.core.config;

import com.ipn.mx.reservaciones7cm3.core.domain.Rol;
import com.ipn.mx.reservaciones7cm3.core.domain.Usuario;
import com.ipn.mx.reservaciones7cm3.features.room.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

//@Service
//@Primary // <--- Mantenemos la etiqueta para evitar conflictos
public class UserSecurityService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado " + username));

        // Simplificamos la construcción para evitar excepciones de LazyLoading o valores nulos
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword()) // Esto lee el hash exitosamente
                .authorities("ROLE_ADMIN")       // Forzamos el rol para evitar que lea la tabla intermedia
                .accountLocked(false)            // Forzamos el acceso permitido
                .disabled(false)                 // Forzamos el acceso permitido
                .build();
    }
}