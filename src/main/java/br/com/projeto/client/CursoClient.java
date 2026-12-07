
package br.com.projeto.client;

import br.com.projeto.model.Curso;

import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

public class CursoClient {

    public static void main(String[] args) {

        try {

            URL url = new URL(
                    "http://127.0.0.1:9877/cursos?wsdl"
            );

            QName qname = new QName(
                    "http://service.projeto.com.br/",
                    "CursoServerImplService"
            );

            Service service = Service.create(url, qname);

            CursoServer cliente = service.getPort(CursoServer.class);

            System.out.println("Conectado ao Web Service de Cursos!");

            Curso curso = new Curso(
                    10,
                    "Java",
                    40,
                    "Curso de programação Java"
            );

            System.out.println("\nCADASTRANDO CURSO:");
            System.out.println(cliente.cadastrarCurso(curso));

            System.out.println("\nCONSULTANDO CURSO:");

            Curso cursoEncontrado = cliente.consultarCursos(10);

            if (cursoEncontrado != null) {
                System.out.println("Nome: " + cursoEncontrado.getNome());
                System.out.println("Carga horária: " + cursoEncontrado.getCargaHoraria());
                System.out.println("Descrição: " + cursoEncontrado.getDescricao());
            }

            System.out.println("\nLISTANDO CURSOS:");

            for (Curso c : cliente.listarCursos()) {
                System.out.println(c.getId() + " - " + c.getNome());
            }

            System.out.println("\nATUALIZANDO CURSO:");

            curso.setCargaHoraria(60);

            System.out.println(cliente.atualizarCurso(curso));

            System.out.println("\nTENTANDO EXCLUIR CURSO:");
            System.out.println(cliente.excluirCurso(10));

        } catch (Exception e) {

            System.out.println(
                    "Erro ao consumir o Web Service: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}
