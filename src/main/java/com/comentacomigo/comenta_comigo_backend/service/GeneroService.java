package com.comentacomigo.comenta_comigo_backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.comentacomigo.comenta_comigo_backend.model.Genero;
import com.comentacomigo.comenta_comigo_backend.repository.GeneroRepository;
import com.comentacomigo.comenta_comigo_backend.repository.ObraRepository;

@Service
public class GeneroService {

    private final GeneroRepository repository;
    private final ObraRepository obraRepository;

    public GeneroService(GeneroRepository repository, ObraRepository obraRepository) {
        this.repository = repository;
        this.obraRepository = obraRepository;
    }

    public List<Genero> listar() {
        return repository.findAll();
    }

    public Genero buscarPorId(Long id) {
        return buscarEntidade(id);
    }

    public Genero criar(Genero genero) {

        validarNome(genero);

        if (repository.existsByNome(genero.getNome())) {
            throw nomeJaCadastrado();
        }

        return repository.save(genero);
    }

    public Genero atualizar(Long id, Genero dados) {

        Genero genero = buscarEntidade(id);

        validarNome(dados);

        if (!genero.getNome().equals(dados.getNome())
                && repository.existsByNome(dados.getNome())) {
            throw nomeJaCadastrado();
        }

        genero.setNome(dados.getNome());

        return repository.save(genero);
    }

    public void excluir(Long id) {

        Genero genero = buscarEntidade(id);

        if (obraRepository.existsByGenerosId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Gênero está em uso por alguma obra");
        }

        repository.delete(genero);
    }

    private Genero buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Gênero não encontrado"));
    }

    private void validarNome(Genero genero) {
        if (genero.getNome() == null || genero.getNome().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Informe o nome do gênero");
        }
    }

    private ResponseStatusException nomeJaCadastrado() {
        return new ResponseStatusException(
                HttpStatus.CONFLICT, "Gênero já cadastrado");
    }
}

