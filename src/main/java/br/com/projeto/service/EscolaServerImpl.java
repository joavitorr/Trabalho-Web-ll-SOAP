package br.com.projeto.service;

import br.com.projeto.controller.AlunoController;
import br.com.projeto.controller.CursoController;
import br.com.projeto.model.Aluno;
import br.com.projeto.model.Curso;
import jakarta.jws.WebService;

import java.util.List;

@WebService(endpointInterface = "br.com.projeto.service.EscolaServer")
public class EscolaServerImpl implements EscolaServer {

    private final AlunoController alunoController = new AlunoController();
    private final CursoController controller = new CursoController();

    public String cadastrarCurso(Curso curso) {
        return controller.cadastrarCurso(curso);
    }

    public Curso consultarCursos(int id) {
        return controller.consultarCurso(id);
    }

    public String atualizarCurso(Curso curso) {
        return controller.atualizarCurso(curso);
    }

    public String excluirCurso(int id) {
        return controller.excluirCurso(id);
    }

    public List<Curso> listarCursos() {
        return controller.listarCursos();
    }

    public String cadastrarAluno(Aluno aluno) {
        return alunoController.cadastrarAluno(aluno);
    }

    public Aluno consultarAluno(int id) {
        return alunoController.consultarAluno(id);
    }

    public String atualizarAluno(Aluno aluno) {
        return alunoController.atualizarAluno(aluno);
    }

    public String excluirAluno(int id) {
        return alunoController.excluirAluno(id);
    }

    public List<Aluno> listarAlunos() {
        return alunoController.listarAlunos();
    }

    public String matricularAluno(int alunoId, int cursoId) {
        return alunoController.matricularAluno(alunoId, cursoId);
    }

    public String cancelarMatricula(int alunoId, int cursoId) {
        return alunoController.cancelarMatricula(alunoId, cursoId);
    }

    public List<Aluno> listarAlunosDoCurso(int cursoId) {
        return cursoController.listarAlunosDoCurso(cursoId);
    }
}
