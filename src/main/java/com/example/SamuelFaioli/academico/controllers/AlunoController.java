package com.example.SamuelFaioli.academico.controllers;

import com.example.SamuelFaioli.academico.models.Aluno;
import com.example.SamuelFaioli.academico.services.AlunoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/v1/aluno")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @GetMapping
    public ResponseEntity<List<Aluno>> getAllAlunos() {
        return new ResponseEntity<>(alunoService.getAllAlunos(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> getAlunoById(@PathVariable Long id) {
        return new ResponseEntity<>(alunoService.getAlunoById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Aluno> createAluno(@RequestBody Aluno novoAluno) {
        return new ResponseEntity<>(alunoService.createAluno(novoAluno), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aluno> updateAluno(@PathVariable Long id, @RequestBody Aluno alunoAtualizado) {
        if ( alunoAtualizado == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(alunoService.updateAluno(id, alunoAtualizado), HttpStatus.OK);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Aluno> deleteAluno(@PathVariable Long id) {
        Aluno alunoDeletado = alunoService.deleteAluno(id);
        if (alunoDeletado == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
            return new ResponseEntity<>(alunoDeletado, HttpStatus.OK);
    }
}