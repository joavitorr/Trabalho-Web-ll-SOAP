package br.com.projeto.service;

import br.com.projeto.model.Curso;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface CursoServe {

    @WebMethod int cadastrarCurso(Curso curso);
    @WebMethod int consultarCurso(int id);
    @WebMethod int atualizarCurso(Curso curso);
    @WebMethod List<Curso> listarCurso();


}
