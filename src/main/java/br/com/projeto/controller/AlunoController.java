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

        Aluno aluno = new Aluno(
                alunosCadastrado.getId(),
                alunosCadastrado.getNome(),
                alunosCadastrado.getEmail(),
                alunosCadastrado.getIdade()
        );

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

        Aluno existente = consultarAluno(alunoAtualizado.getId());


        if (existente == null) {
            return "Aluno não encontrado";
        }

        existente.setNome(alunoAtualizado.getNome());
        existente.setEmail(alunoAtualizado.getEmail());
        existente.setIdade(alunoAtualizado.getIdade());

        return "Aluno atualizado com sucesso!";
    }

    public String excluirAluno(int id) {
        Aluno aluno = consultarAluno(id);

        if (aluno == null) {
            return "Aluno não encontrado.";
        }

        for (Curso curso : new ArrayList<>(aluno.getCursos())) {
            aluno.removerCurso(curso);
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

        if (aluno.estaMatriculado(curso)) {
            return "Aluno já está matriculado neste curso.";
        }

        aluno.adicionarCurso(curso);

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

        if (!aluno.estaMatriculado(curso)) {
            return "Aluno não está matriculado nesse curso";
        }

        aluno.removerCurso(curso);

        return "Matrícula cancelada com sucesso";
    }
}
