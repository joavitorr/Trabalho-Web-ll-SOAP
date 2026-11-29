package br.com.projeto.service;

import br.com.projeto.model.Aluno;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface AlunoServer {

    @WebMethod String cadastrarAluno(Aluno aluno);
    @WebMethod Aluno consultarAluno(int id);
    @WebMethod String atualizarAluno(Aluno aluno);
    @WebMethod String excluirAluno(int id);
    @WebMethod List<Aluno> listarAlunos();

}
