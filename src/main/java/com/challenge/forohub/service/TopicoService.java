package com.challenge.forohub.service;
package com.challenge.forohub.service;

import com.challenge.forohub.dto.TopicoRequest;
import com.challenge.forohub.dto.TopicoResponse;
import com.challenge.forohub.model.*;
import com.challenge.forohub.repository.TopicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;

    public TopicoService(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public TopicoResponse crearTopico(TopicoRequest request) {
        Usuario autor = new Usuario(); // Aquí deberías buscarlo o crearlo
        autor.setNombre(request.autorNombre());

        Curso curso = new Curso(); // Aquí deberías buscarlo o crearlo
        curso.setNombre(request.cursoNombre());

        Topico topico = new Topico();
        topico.setTitulo(request.titulo());
        topico.setMensaje(request.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        topicoRepository.save(topico);

        return new TopicoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus().name(),
                autor.getNombre(),
                curso.getNombre()
        );
    }

    public List<TopicoResponse> listar() {
        return topicoRepository.findAll().stream().map(topico -> new TopicoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus().name(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        )).collect(Collectors.toList());
    }
}
