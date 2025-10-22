package com.example.academia.repository;

import com.example.academia.entity.Aluno;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface AlunoRepositoryCustom {
    Page<Aluno> buscarPorFiltro(String nome, Long planoId, LocalDate nascimentoDe, LocalDate nascimentoAte, Pageable pageable);
}
