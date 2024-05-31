package br.eng.ricardoperes.srvautenticacao.controller;

import br.eng.ricardoperes.srvautenticacao.dto.AuthenticationDto;
import br.eng.ricardoperes.srvautenticacao.dto.LoginResponseDto;
import br.eng.ricardoperes.srvautenticacao.dto.RegisterDto;
import br.eng.ricardoperes.srvautenticacao.model.User;
import br.eng.ricardoperes.srvautenticacao.repository.UserRepository;
import br.eng.ricardoperes.srvautenticacao.service.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserRepository repository;
    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDto dto) {
        var userLogin = new UsernamePasswordAuthenticationToken(dto.login(), dto.password());
        var auth = this.authenticationManager.authenticate(userLogin);
        var token = tokenService.generateToken((User) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDto(token));
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Valid RegisterDto dto) {
        if (this.repository.findByLogin(dto.login()) != null) return ResponseEntity.badRequest().build();
        String senhaCript = new BCryptPasswordEncoder().encode(dto.password());
        User user = new User(dto.login(), senhaCript, dto.role());
        this.repository.save(user);

        return ResponseEntity.ok().build();
    }
}
