package br.com.projeto.controller;

import br.com.projeto.model.Aluno;
import br.com.projeto.model.Curso;

import java.util.ArrayList;
import java.util.List;

public class CursoController {

    private static final List<Curso> cursos = new ArrayList<>();

    public String cadastrarCurso(Curso cursoCriado) {
        if (cursoCriado == null) {
            return "Curso inválido";
        }

        if (consultarCurso(cursoCriado.getId()) != null) {
            return "Já existe um curso com esse ID";
        }

        Curso curso = new Curso(
                cursoCriado.getId(),
                cursoCriado.getNome(),
                cursoCriado.getCargaHoraria(),
                cursoCriado.getDescricao()
        );

        cursos.add(curso);

        return "Curso cadastrado com sucesso!";
    }

    public Curso consultarCurso(int id) {

        for (Curso curso : cursos) {
            if (curso.getId() == id) {
                return curso;
            }
        }

        return null;
    }

    public String atualizarCurso(Curso curso) {

        if (curso == null) {
        return "Curso inválido";
        }

        Curso existente = consultarCurso(curso.getId());

        if (existente == null) {
            return "Curso não encontrado";
        }

        existente.setNome(curso.getNome());
        existente.setCargaHoraria(curso.getCargaHoraria());
        existente.setDescricao(curso.getDescricao());

        return "Curso não encontrado";
    }

    public String excluirCurso(int id) {

        Curso curso = consultarCurso(id);

        if (curso == null) {
            return "Curso não encontrado.";
        }

        if (curso.possuiAlunos()) {
            return "Não é possível excluir um curso com alunos matriculados";
        }

        cursos.remove(curso);

        return "Curso excluído com sucesso.";
    }
    public List<Curso> listarCursos() {
        return new ArrayList<>(cursos);
    }

    public List<Aluno> listarAlunosDoCurso(int cursoId) {

        Curso curso = consultarCurso(cursoId);

        if (curso == null) {
            throw new IllegalArgumentException("Curso não encontrado.");
        }

        return new ArrayList<>(curso.getAlunos());

    }
}
