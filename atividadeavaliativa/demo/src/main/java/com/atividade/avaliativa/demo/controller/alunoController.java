package com.atividade.avaliativa.demo.controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/alunos")


public class alunoController {

    private List<String> alunos = new ArrayList<>();

    //GET - retorna lista de alunos
    @GetMapping
    public List<String> listarAlunos() {
        return alunos;
    }

    //POST - adicionar novo aluno
    @PostMapping
    public String adicionarAlunos(@RequestBody String nome) {
        alunos.add(nome);
        return "Aluno adicionado" + nome;
    }

    // PUT - atualizar aluno pelo indice
    @PutMapping("/{id}")
    public String atualizarAlunos(@PathVariable int id, @RequestBody String novoNome){
        if (id >= 0 && id < alunos.size()){
            alunos.set(id,novoNome);
            return "Aluno atualizado para: " + novoNome;
        }
        return "Aluno não encontrado";
    }

    // DELETE - remove aluno pelo índice
    @DeleteMapping("/{id}")
    public String removeAluno(@PathVariable int id) {
        if (id >= 0 && id < alunos.size()){
            String removido = alunos.remove(id);
            return "Aluno removido" + removido;
        }
        return "aluno não encontrado: ";
    }
}
