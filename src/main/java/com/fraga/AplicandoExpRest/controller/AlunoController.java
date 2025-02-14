package com.fraga.AplicandoExpRest.controller;

import com.fraga.AplicandoExpRest.Entity.Aluno;
import com.fraga.AplicandoExpRest.Entity.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aluno")
public class AlunoController {
    @Autowired
    AlunoRepository alunoRepository;

    @GetMapping
    public List<Aluno> listAluno(){
        System.out.println("Recuperando lista de alunos");
        return alunoRepository.findAll();
    }

    @PostMapping
    public void salvarAluno(@RequestBody Aluno alunoNovo) {
        System.out.println("Salvando aluno "+ alunoNovo.getName() +".");
        alunoRepository.save(alunoNovo);
    }
}
