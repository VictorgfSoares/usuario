package com.VictorgfSoares.usuario.business;


import com.VictorgfSoares.usuario.business.DTO.UsuarioDTO;
import com.VictorgfSoares.usuario.business.converter.UsuarioConverter;
import com.VictorgfSoares.usuario.infrastructure.entity.Usuario;
import com.VictorgfSoares.usuario.infrastructure.exceptions.ConflictException;
import com.VictorgfSoares.usuario.infrastructure.exceptions.ResourceNotFoundException;
import com.VictorgfSoares.usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {
        emailExiste(usuarioDTO.getEmail());
        usuarioDTO.setSenha(passwordEncoder.encode(usuarioDTO.getSenha()));
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        return usuarioConverter.paraUsuarioDTO
                (usuarioRepository.save(usuario));
    }


    public void emailExiste(String email){
        try {
            boolean existe = verificaEmailExistente(email);
            if (existe) {
                throw new ConflictException("Email já cadastrado" +  email);
            }

        }catch (Exception e){
            throw new ConflictException("Email já cadastrado", e.getCause());
        }
    }

    public Boolean verificaEmailExistente(String email){

        return usuarioRepository.existsByEmail(email);
    }

    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                () -> new ResourceNotFoundException("Email não encotrado "+ email));
    }

    public void deletarUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
    }
}

