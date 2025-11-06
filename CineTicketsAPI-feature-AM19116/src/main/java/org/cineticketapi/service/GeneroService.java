package org.cineticketapi.service;

import org.cineticketapi.dto.GeneroDto;
import org.cineticketapi.mapper.GeneroMapper;
import org.cineticketapi.model.Genero;
import org.cineticketapi.repository.GeneroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional
public class GeneroService {

    private final GeneroRepository generoRepository;

    public GeneroService(GeneroRepository generoRepository) {
        this.generoRepository = generoRepository;
    }

    @Transactional(readOnly = true)
    public List<GeneroDto> findAll() {
        return generoRepository.findAll()
                .stream()
                .map(GeneroMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GeneroDto findById(Long id) {
        Genero genero = generoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Género no encontrado"));
        return GeneroMapper.toDto(genero);
    }

    public GeneroDto create(GeneroDto dto) {
        Genero entity = GeneroMapper.toEntity(dto);
        entity.setId(null); // asegurar creación
        Genero saved = generoRepository.save(entity);
        return GeneroMapper.toDto(saved);
    }

    public GeneroDto update(Long id, GeneroDto dto) {
        Genero existing = generoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Género no encontrado"));
        GeneroMapper.updateEntity(existing, dto);
        Genero saved = generoRepository.save(existing);
        return GeneroMapper.toDto(saved);
    }

    public void delete(Long id) {
        if (!generoRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Género no encontrado");
        }
        generoRepository.deleteById(id);
    }
}
