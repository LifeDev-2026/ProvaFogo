package com.studsis.stud_sis.controller;

import com.studsis.stud_sis.dto.UnidadeMedidaRequestDTO;
import com.studsis.stud_sis.dto.UnidadeMedidaResponseDTO;
import com.studsis.stud_sis.service.UnidadeMedidaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/unidadeMedida")
public class UnidadeMedidaController {

    private final UnidadeMedidaService unidadeMedidaService;

    public UnidadeMedidaController(UnidadeMedidaService unidadeMedidaService) {
        this.unidadeMedidaService = unidadeMedidaService;
    }


    @GetMapping
    public List<UnidadeMedidaResponseDTO> listar() {
        return unidadeMedidaService.listar();
    }

    @GetMapping("/{id}")
    public UnidadeMedidaResponseDTO buscarPorId(@PathVariable Long id) {
        return unidadeMedidaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UnidadeMedidaResponseDTO criar(@Valid @RequestBody UnidadeMedidaRequestDTO dto) {
        return unidadeMedidaService.criar(dto);
    }

    @PutMapping("/{id}")
    public UnidadeMedidaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid UnidadeMedidaRequestDTO dto) {
        return unidadeMedidaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void   deletar(@PathVariable Long id) {
        unidadeMedidaService.deletar(id);
    }
}