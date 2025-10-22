package com.example.academia.service;

import com.example.academia.entity.Aluno;
import com.example.academia.exception.ResourceNotFoundException;
import com.example.academia.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AlunoService {
    @Autowired
    private AlunoRepository alunoRepository;

    public Page<Aluno> buscarAlunos(String nome, Long planoId, LocalDate de, LocalDate ate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("nome").ascending());
        return alunoRepository.buscarPorFiltro(nome, planoId, de, ate, pageable);
    }

    public Aluno criarAluno(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public Aluno buscarPorId(Long id) {
        return alunoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado: " + id));
    }

    public Aluno atualizar(Long id, Aluno dados) {
        Aluno a = buscarPorId(id);
        a.setNome(dados.getNome());
        a.setEmail(dados.getEmail());
        a.setTelefone(dados.getTelefone());
        a.setDataNascimento(dados.getDataNascimento());
        a.setPlano(dados.getPlano());
        return alunoRepository.save(a);
    }

    public void deletar(Long id) {
        alunoRepository.deleteById(id);
    }
}
