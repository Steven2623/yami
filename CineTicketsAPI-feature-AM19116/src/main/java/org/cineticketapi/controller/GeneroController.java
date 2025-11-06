package org.cineticketapi.controller;

import jakarta.validation.Valid;
import org.cineticketapi.dto.GeneroDto;
import org.cineticketapi.service.GeneroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/generos")
public class GeneroController {

    private final GeneroService generoService;

    public GeneroController(GeneroService generoService) {
        this.generoService = generoService;
    }

    @GetMapping
    public ResponseEntity<List<GeneroDto>> getAll() {
        return ResponseEntity.ok(generoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(generoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<GeneroDto> create(@Valid @RequestBody GeneroDto dto) {
        GeneroDto created = generoService.create(dto);
        return ResponseEntity
                .created(URI.create("/api/generos/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroDto> update(@PathVariable Long id, @Valid @RequestBody GeneroDto dto) {
        return ResponseEntity.ok(generoService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        generoService.delete(id);
    }
}
