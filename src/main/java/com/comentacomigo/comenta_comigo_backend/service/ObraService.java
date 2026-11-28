package com.comentacomigo.comenta_comigo_backend.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.comentacomigo.comenta_comigo_backend.model.Genero;
import com.comentacomigo.comenta_comigo_backend.model.Obra;
import com.comentacomigo.comenta_comigo_backend.repository.AvaliacaoRepository;
import com.comentacomigo.comenta_comigo_backend.repository.ComentarioRepository;
import com.comentacomigo.comenta_comigo_backend.repository.GeneroRepository;
import com.comentacomigo.comenta_comigo_backend.repository.ObraRepository;

@Service
public class ObraService {

    private final ObraRepository repository;
    private final GeneroRepository generoRepository;
    private final ComentarioRepository comentarioRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public ObraService(
            ObraRepository repository,
            GeneroRepository generoRepository,
            ComentarioRepository comentarioRepository,
            AvaliacaoRepository avaliacaoRepository) {
        this.repository = repository;
        this.generoRepository = generoRepository;
        this.comentarioRepository = comentarioRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    public List<Obra> listar() {
        return repository.findAll();
    }

    public Obra buscarPorId(Long id) {
        return buscarEntidade(id);
    }

    public Obra criar(Obra obra) {

        validar(obra);

        obra.setGeneros(resolverGeneros(obra.getGeneros()));

        return repository.save(obra);
    }

    public Obra atualizar(Long id, Obra dados) {

        Obra obra = buscarEntidade(id);

        validar(dados);

        obra.setTitulo(dados.getTitulo());
        obra.setTipo(dados.getTipo());
        obra.setAnoLancamento(dados.getAnoLancamento());
        obra.setSinopse(dados.getSinopse());
        obra.setCapaUrl(dados.getCapaUrl());

        if (dados.getGeneros() != null) {
            obra.setGeneros(resolverGeneros(dados.getGeneros()));
        }

        return repository.save(obra);
    }

    @Transactional
    public void excluir(Long id) {

        Obra obra = buscarEntidade(id);

        comentarioRepository.deleteByObraId(id);
        avaliacaoRepository.deleteByObraId(id);

        repository.delete(obra);
    }

    private Obra buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Obra não encontrada"));
    }

    private void validar(Obra obra) {
        if (obra.getTitulo() == null || obra.getTitulo().isBlank() || obra.getTipo() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Informe o título e o tipo da obra");
        }
    }

    private Set<Genero> resolverGeneros(Set<Genero> recebidos) {

        Set<Genero> resultado = new HashSet<>();

        if (recebidos == null) {
            return resultado;
        }

        for (Genero recebido : recebidos) {

            if (recebido.getId() == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST, "Informe o id de cada gênero");
            }

            Genero genero = generoRepository.findById(recebido.getId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Gênero não encontrado"));

            resultado.add(genero);
        }

        return resultado;
    }
}
 