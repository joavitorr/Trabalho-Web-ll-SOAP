package br.com.projeto.controller;

import br.com.projeto.model.Aluno;
import br.com.projeto.model.Curso;


import java.util.ArrayList;
import java.util.List;

public class AlunoController {

    private static final List<Aluno> alunos = new ArrayList<>();

    private final CursoController cursoController = new CursoController();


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

        Aluno aluno = consultarAluno(id);

        if (aluno == null) {
            return "Aluno não encontrado.";
        }

        for (Integer cursoId : aluno.getCursosIds()) {

            Curso curso = cursoController.consultarCurso(cursoId);

            if (curso != null) {
                curso.removerAluno(id);
            }
        }

        alunos.remove(aluno);

        return "Aluno excluído com sucesso!";
    }

    public List<Aluno> listarAlunos() {
        return new ArrayList<>(alunos);
    }

    public String matricularAluno(int alunoId, int cursoId) {

        Aluno aluno = consultarAluno(alunoId);

        if (aluno == null) {
            return "Aluno não encontrado.";
        }

        Curso curso = cursoController.consultarCurso(cursoId);

        if (curso == null) {
            return "Curso não encontrado.";
        }

        if (aluno.getCursosIds().contains(cursoId)) {
            return "Aluno já está matriculado neste curso.";
        }

        aluno.adicionarCurso(cursoId);
        curso.adicionarAluno(alunoId);

        return "Aluno matriculado com sucesso!";

    }

    public String cancelarMatricula(int alunoId, int cursoId) {

        Aluno aluno = consultarAluno(alunoId);
        Curso curso = cursoController.consultarCurso(cursoId);

        if (curso == null) {
            return "Curso não encontrado.";
        }

        if (aluno == null) {
            return "Aluno não encontrado";
        }

        if (!aluno.getCursosIds().contains(cursoId)) {
            return "Aluno não está matriculado nesse curso";
        }

        aluno.removerCurso(cursoId);
        curso.removerAluno(alunoId);

        return "Matrícula cancelada com sucesso";
    }
}
