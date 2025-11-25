package com.example.SamuelFaioli.academico.repositories;

import com.example.SamuelFaioli.academico.models.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
