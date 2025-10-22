package com.example.academia.repository;

import com.example.academia.entity.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class AlunoRepositoryImpl implements AlunoRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<Aluno> buscarPorFiltro(String nome, Long planoId, LocalDate nascimentoDe, LocalDate nascimentoAte, Pageable pageable) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Aluno> cq = cb.createQuery(Aluno.class);
        Root<Aluno> root = cq.from(Aluno.class);
        List<Predicate> predicates = new ArrayList<>();

        if (nome != null && !nome.isBlank()) {
            predicates.add(cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%"));
        }
        if (planoId != null) {
            predicates.add(cb.equal(root.get("plano").get("id"), planoId));
        }
        if (nascimentoDe != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dataNascimento"), nascimentoDe));
        }
        if (nascimentoAte != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dataNascimento"), nascimentoAte));
        }

        cq.where(predicates.toArray(new Predicate[0]));
        cq.orderBy(cb.asc(root.get("nome")));

        TypedQuery<Aluno> query = em.createQuery(cq);
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
        List<Aluno> resultList = query.getResultList();

        // count query
        CriteriaQuery<Long> countQuery = cb.createQuery(Long.class);
        Root<Aluno> countRoot = countQuery.from(Aluno.class);
        countQuery.select(cb.count(countRoot));
        List<Predicate> countPreds = new ArrayList<>();
        if (nome != null && !nome.isBlank()) {
            countPreds.add(cb.like(cb.lower(countRoot.get("nome")), "%" + nome.toLowerCase() + "%"));
        }
        if (planoId != null) {
            countPreds.add(cb.equal(countRoot.get("plano").get("id"), planoId));
        }
        if (nascimentoDe != null) {
            countPreds.add(cb.greaterThanOrEqualTo(countRoot.get("dataNascimento"), nascimentoDe));
        }
        if (nascimentoAte != null) {
            countPreds.add(cb.lessThanOrEqualTo(countRoot.get("dataNascimento"), nascimentoAte));
        }
        if (!countPreds.isEmpty()) {
            countQuery.where(countPreds.toArray(new Predicate[0]));
        }

        Long total = em.createQuery(countQuery).getSingleResult();

        return new PageImpl<>(resultList, pageable, total);
    }
}
