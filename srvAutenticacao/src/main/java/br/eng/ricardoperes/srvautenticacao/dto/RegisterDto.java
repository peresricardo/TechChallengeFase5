package br.eng.ricardoperes.srvautenticacao.dto;

import br.eng.ricardoperes.srvautenticacao.model.UserRole;

public record RegisterDto(
        String login,
        String password,
        UserRole role
) {}