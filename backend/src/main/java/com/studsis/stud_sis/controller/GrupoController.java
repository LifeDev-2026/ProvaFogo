package com.studsis.stud_sis.controller;

import com.studsis.stud_sis.dto.GrupoRequestDTO;
import com.studsis.stud_sis.dto.GrupoResponseDTO;
import com.studsis.stud_sis.service.GrupoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController //Essa classe é um Controller que recebe requisições HTTP e retorna dados diretamente, geralmente em JSON.
@RequestMapping("/api/grupos") //Essa anotação define um caminho base (URL) para os métodos daquele Controller.
public class GrupoController {

    private final GrupoService grupoService; //significa que seu GrupoController possui uma dependência do GrupoService

    public GrupoController(GrupoService grupoService) {
        this.grupoService = grupoService;
    }// construtor com argumentos do controller

    @GetMapping //Quando chegar uma requisição HTTP do tipo GET para essa URL, execute este metodo.
    public List<GrupoResponseDTO> listar() {
        return grupoService.listar();
    }

    @GetMapping("/{id}") // Quando receber um GET com id em /api/grupos/{id} execute:
    public GrupoResponseDTO buscarPorId(@PathVariable Long id) {
        return grupoService.buscarPorId(id);
    }
    //@PathVariable serve para pegar valores que fazem parte do caminho da URL.

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) //serve para definir qual código HTTP sua API deve devolver quando esse metodo for executado.
    public GrupoResponseDTO criar(@Valid @RequestBody GrupoRequestDTO dto) {
        return grupoService.criar(dto);
    }
    //@RequestBody -Pegue o JSON enviado no corpo da requisição HTTP e transforme em um GrupoRequestDTO
    //@Valid Antes de executar o metodo, valide esse GrupoRequestDTO usando as regras de validação que foram colocadas nele.

    @PutMapping("/{id}")
    public GrupoResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody GrupoRequestDTO dto) {
        return grupoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        grupoService.deletar(id);
    }

}
