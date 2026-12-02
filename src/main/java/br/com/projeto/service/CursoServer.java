package br.com.projeto.service;

import br.com.projeto.model.Curso;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface CursoServer {

    @WebMethod String cadastrarCurso(Curso curso);
    @WebMethod Curso consultarCursos(int id);
    @WebMethod String atualizarCurso(Curso curso);
    @WebMethod String excluirCurso(int id);
    @WebMethod List<Curso> listarCursos();


}
