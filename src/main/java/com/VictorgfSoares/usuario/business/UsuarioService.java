package com.VictorgfSoares.usuario.business;


import com.VictorgfSoares.usuario.business.DTO.UsuarioDTO;
import com.VictorgfSoares.usuario.business.converter.UsuarioConverter;
import com.VictorgfSoares.usuario.infrastructure.entity.Usuario;
import com.VictorgfSoares.usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        return usuarioConverter.paraUsuarioDTO
                (usuarioRepository.save(usuario));
    }
}

