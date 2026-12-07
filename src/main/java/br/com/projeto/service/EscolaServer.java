package br.com.projeto.service;

import br.com.projeto.model.Aluno;
import br.com.projeto.model.Curso;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface EscolaServer {

    @WebMethod String cadastrarAluno(Aluno aluno);
    @WebMethod Aluno consultarAluno(int id);
    @WebMethod String atualizarAluno(Aluno aluno);
    @WebMethod String excluirAluno(int id);
    @WebMethod List<Aluno> listarAlunos();

    @WebMethod String cadastrarCurso(Curso curso);
    @WebMethod Curso consultarCurso (int id);
    @WebMethod String atualizarCurso (Curso curso);
    @WebMethod String excluirCurso (int id);
    @WebMethod List<Curso> listarCursos();


    @WebMethod String matricularAluno(int alunoId, int cursoId);
    @WebMethod String cancelarMatricula(int alunoId, int cursoId);
    @WebMethod List<Aluno> listarAlunosDoCurso(int cursoId);
}
