package br.com.projeto.service;

import br.com.projeto.controller.AlunoController;
import br.com.projeto.model.Aluno;

import jakarta.jws.WebService;

import java.awt.*;
import java.util.List;

@WebService(endpointInterface = "br.com.projeto.service.AlunoServer")
public class AlunoServerImpl implements AlunoServer {

    public final AlunoController controller = new AlunoController();


    public String cadastrarAluno(Aluno aluno) {
        return controller.cadastrarAluno(aluno);
    }

    public Aluno consultarAluno(int id) {
        return controller.consultarAluno(id);
    }

    public String atualizarAluno(Aluno aluno) {
        return controller.atualizarAluno(aluno);
    }

    public String excluirAluno(int id) {
        return controller.excluirAluno(id);
    }

    public List<Aluno> listarAlunos() {
        return controller.listarAlunos();
    }
}
