package br.com.projeto.client;

import br.com.projeto.model.Aluno;
import br.com.projeto.model.Curso;
import br.com.projeto.service.EscolaServer;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URI;
import java.net.URL;

public class AlunoClient {
    static void main() {
        try {
            // Um único WSDL: o mesmo servidor atende alunos e cursos
            URL url = URI.create("http://127.0.0.1:9876/escola?wsdl").toURL();

            QName qname = new QName(
                    "http://service.projeto.com.br/",
                    "EscolaServerImplService"
            );

            Service service = Service.create(url, qname);

            EscolaServer cliente = service.getPort(EscolaServer.class);

            System.out.println("Conectado ao Web Service!");

            // ---------- CURSOS ----------

            System.out.println("\nCADASTRANDO CURSOS:");
            Curso java = new Curso(1, "Programação Java", 80, "Fundamentos de Java e POO");
            Curso web = new Curso(2, "Web Services", 60, "SOAP, WSDL e REST");
            System.out.println(cliente.cadastrarCurso(java));
            System.out.println(cliente.cadastrarCurso(web));

            System.out.println("\nATUALIZANDO CURSO:");
            web.setCargaHoraria(72);
            System.out.println(cliente.atualizarCurso(web));

            // ---------- ALUNOS ----------

            System.out.println("\nCADASTRANDO ALUNOS:");
            Aluno aluno = new Aluno(1, "João", "joao@email.com", 20);
            Aluno maria = new Aluno(2, "Maria", "maria@email.com", 22);
            System.out.println(cliente.cadastrarAluno(aluno));
            System.out.println(cliente.cadastrarAluno(maria));
            System.out.println("ID repetido: " + cliente.cadastrarAluno(aluno));

            System.out.println("\nATUALIZANDO ALUNO:");
            aluno.setIdade(21);
            System.out.println(cliente.atualizarAluno(aluno));

            // ---------- RELACIONAMENTO ----------

            System.out.println("\nMATRICULANDO ALUNOS:");
            System.out.println("João  -> Java: " + cliente.matricularAluno(1, 1));
            System.out.println("João  -> Web:  " + cliente.matricularAluno(1, 2));
            System.out.println("Maria -> Web:  " + cliente.matricularAluno(2, 2));
            System.out.println("Maria -> Web de novo: " + cliente.matricularAluno(2, 2));

            System.out.println("\nCONSULTANDO ALUNO:");
            Aluno alunoEncontrado = cliente.consultarAluno(1);

            if (alunoEncontrado != null) {
                System.out.println("Nome: " + alunoEncontrado.getNome());
                System.out.println("Email: " + alunoEncontrado.getEmail());
                System.out.println("Idade: " + alunoEncontrado.getIdade());
                System.out.println("Cursos: " + alunoEncontrado.getCursos());
            }

            System.out.println("\nLISTANDO ALUNOS:");

            for (Aluno a : cliente.listarAlunos()) {
                System.out.println(a.getId() + " - " + a.getNome() + " | cursos: " + a.getCursos());
            }

            System.out.println("\nLISTANDO CURSOS:");

            for (Curso c : cliente.listarCursos()) {
                System.out.println(c.getId() + " - " + c.getNome() + " | " + c.getCargaHoraria() + "h"
                        + " | alunos: " + cliente.listarAlunosDoCurso(c.getId()));
            }

            // ---------- REGRA DE NEGÓCIO ----------

            System.out.println("\nEXCLUINDO CURSO COM ALUNOS:");
            System.out.println(cliente.excluirCurso(2));

            System.out.println("\nCANCELANDO MATRÍCULA:");
            System.out.println(cliente.cancelarMatricula(2, 2));
            System.out.println("Alunos do curso 2: " + cliente.listarAlunosDoCurso(2));

            System.out.println("\nEXCLUINDO ALUNO:");
            System.out.println(cliente.excluirAluno(1));
            System.out.println("Alunos do curso 2: " + cliente.listarAlunosDoCurso(2));

            System.out.println("\nEXCLUINDO CURSO SEM ALUNOS:");
            System.out.println(cliente.excluirCurso(2));

            // ---------- VALIDAÇÃO ----------

            System.out.println("\nTESTANDO VALIDAÇÃO:");

            try {
                new Aluno(3, "Ana", "email-invalido", 19);
            } catch (IllegalArgumentException e) {
                System.out.println("Email inválido: " + e.getMessage());
            }

            try {
                new Curso(3, "   ", 40, "Banco de dados");
            } catch (IllegalArgumentException e) {
                System.out.println("Nome em branco: " + e.getMessage());
            }

            // Aluno montado sem nome: quem barra é o servidor (volta como SOAP Fault)
            try {
                Aluno semNome = new Aluno();
                semNome.setId(4);
                semNome.setEmail("sem.nome@email.com");
                semNome.setIdade(30);
                cliente.cadastrarAluno(semNome);
            } catch (Exception e) {
                System.out.println("Aluno sem nome enviado ao servidor: " + e.getMessage());
            }
        } catch (Exception e) {

            System.out.println(
                    "Erro ao consumir o Web Service: " + e.getMessage()
            );

            e.printStackTrace();
        }


    }
}
