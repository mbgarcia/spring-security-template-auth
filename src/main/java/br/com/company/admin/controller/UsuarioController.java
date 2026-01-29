package br.com.company.admin.controller;


import br.com.company.admin.dto.UsuarioRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/usuarios")
public class UsuarioController {

    @PostMapping("/novo/")
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrarUsuario(@Valid @RequestBody UsuarioRequestDTO requestDTO) {
        System.out.println("cadastro");

    }

    @DeleteMapping("/inativar/")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void inativarUsuario(@Valid @RequestBody UsuarioRequestDTO requestDTO) {

    }
}
