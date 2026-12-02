package br.com.projeto.controller;

import br.com.projeto.model.Curso;

import java.util.ArrayList;
import java.util.List;

public class CursoController {

    private static final List<Curso> cursos = new ArrayList<>();

    private final AlunoController alunoController = new AlunoController();

    public String cadastrarCurso(Curso curso) {
        if (curso == null) {
            return "Curso inválido";
        }

        for (Curso existente : cursos) {
            if (existente.getId() == curso.getId()) {
                return "Já existe um curso com esse ID";
            }
        }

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

        for (int i = 0; i < cursos.size(); i++) {
            if (cursos.get(i).getId() == curso.getId()) {

                cursos.set(i, curso);

                return "Curso atualizado com sucesso";
            }
        }

        return "Curso não encontrado";
    }

    public String excluirCurso(int id) {

        Curso curso = consultarCurso(id);

        if (curso == null) {
            return "Curso não encontrado.";
        }

        if (!curso.getAlunosIds().isEmpty()) {
            return "Não é possível excluir com alunos matrículas";
        }

        cursos.remove(curso);

        return "Curso excluído com sucesso.";
    }
    public List<Curso> listarCursos() {
        return new ArrayList<>(cursos);
    }
}
