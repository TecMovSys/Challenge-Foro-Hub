package com.challenge.forohub.controller;

import com.challenge.forohub.dto.TopicoRequest;
import com.challenge.forohub.dto.TopicoResponse;
import com.challenge.forohub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @PostMapping
    public TopicoResponse crear(@RequestBody @Valid TopicoRequest request) {
        return topicoService.crearTopico(request);
    }

    @GetMapping
    public List<TopicoResponse> listar() {
        return topicoService.listar();
    }
}
