package br.eng.ricardoperes.srvautenticacao.dto;

public record AuthenticationDto(
        String login,
        String password
) {}
