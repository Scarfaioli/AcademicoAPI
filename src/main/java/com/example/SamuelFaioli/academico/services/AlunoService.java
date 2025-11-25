package com.example.SamuelFaioli.academico.services;

import com.example.SamuelFaioli.academico.models.Aluno;
import com.example.SamuelFaioli.academico.repositories.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public List<Aluno> getAllAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno getAlunoById(@PathVariable Long id) {
        return alunoRepository.findById(id).get();
    }

    public Aluno createAluno(@RequestBody Aluno novoAluno) {
        return alunoRepository.save(novoAluno);
    }

    public Aluno updateAluno(@PathVariable Long id, @RequestBody Aluno alunoAtualizado) {
        if(alunoRepository.findById(id) != null) {
            Optional<Aluno> aluno = alunoRepository.findById(id)
                    .map(alunoExistente -> {
                        alunoExistente.setNome(alunoAtualizado.getNome());
                        alunoExistente.setEmail(alunoAtualizado.getEmail());
                        alunoExistente.setIdade(alunoAtualizado.getIdade());
                        return alunoRepository.save(alunoExistente);
                    });
            return alunoRepository.findById(id).get();
        }
        return null;
    }

    public Aluno deleteAluno(@PathVariable Long id) {
        if (alunoRepository.existsById(id)) {
            Aluno alunoRemovido = getAlunoById(id);
            alunoRepository.deleteById(id);
            return alunoRemovido;
        }
        return null;
    }
}
