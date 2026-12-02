package br.com.projeto.service;

import br.com.projeto.controller.CursoController;
import br.com.projeto.model.Curso;
import jakarta.jws.WebService;

import java.util.List;

@WebService(endpointInterface = "br.com.projeto.service.CursoServer")
public class CursoServerImpl implements CursoServer {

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
}
