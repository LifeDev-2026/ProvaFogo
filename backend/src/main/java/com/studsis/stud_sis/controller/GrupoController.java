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

@RestController
@RequestMapping("/api/grupos")
public class GrupoController {

    private final GrupoService grupoService;

    public GrupoController(GrupoService grupoService) {
        this.grupoService = grupoService;
    }

    @GetMapping
    public List<GrupoResponseDTO> listar() {
        return grupoService.listar();
    }

    @GetMapping("/{id}")
    public GrupoResponseDTO buscarPorId(@PathVariable Long id) {
        return grupoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrupoResponseDTO criar(@Valid @RequestBody GrupoRequestDTO dto) {
        return grupoService.criar(dto);
    }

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
