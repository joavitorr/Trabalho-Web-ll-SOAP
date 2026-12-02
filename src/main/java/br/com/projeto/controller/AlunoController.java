package br.com.projeto.controller;

import br.com.projeto.model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class AlunoController {

    private static final List<Aluno> alunos = new ArrayList<>();

    public String cadastrarAluno(Aluno alunosCadastrado) {

        if (alunosCadastrado == null) {
            return "Aluno inválido.";
        }

        for (Aluno existente : alunos) {

            if (existente.getId() == alunosCadastrado.getId()) {
                return "Já existe um aluno com esse ID.";
            }
        }

        alunos.add(alunosCadastrado);

        return "Aluno cadastrado com sucesso!";
    }

    public Aluno consultarAluno(int id) {

        for (Aluno aluno : alunos) {
            if (aluno.getId() == id) {
                return aluno;
            }
        }

        return null;
    }

    public String atualizarAluno(Aluno alunoAtualizado) {

        if (alunoAtualizado == null) {
            return "Aluno inválido.";
        }

        for (int i = 0; i < alunos.size(); i++) {

            if (alunos.get(i).getId() == alunoAtualizado.getId()) {

                alunos.set(i, alunoAtualizado);

                return "Aluno atualizado com sucesso!";
            }
        }

        return "Aluno não encontrado.";
    }

    public String excluirAluno(int id) {

        boolean removido = alunos.removeIf(
                aluno -> aluno.getId() == id
        );

        return "Aluno não encontrado.";
    }

    public List<Aluno> listarAlunos() {
        return new ArrayList<>(alunos);
    }
}
