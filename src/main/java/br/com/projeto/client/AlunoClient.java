package br.com.projeto.client;

import br.com.projeto.model.Aluno;
import br.com.projeto.service.EscolaServer;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.URL;

public class AlunoClient {
    static void main() {
        try {
            URL url = new URL("http://127.0.0.1:9876/alunos?wsdl");

            QName qname = new QName(
                    "http://service.projeto.com.br/",
                    "AlunoServerImplService"
            );

            Service service = Service.create(url, qname);

            EscolaServer cliente = service.getPort(EscolaServer.class);

            System.out.println("Conectado ao Web Service!");

            Aluno aluno = new Aluno(
                    1,
                    "João",
                    "joao@email.com",
                    20
            );

            System.out.println("\nCADASTRANDO ALUNO:");
            String resultado = cliente.cadastrarAluno(aluno);
            System.out.println(resultado);


            System.out.println("\nCONSULTANDO ALUNO:");
            Aluno alunoEncontrado = cliente.consultarAluno(1);

            if (alunoEncontrado != null) {
                System.out.println("Nome: " + alunoEncontrado.getNome());
                System.out.println("Email: " + alunoEncontrado.getEmail());
                System.out.println("Idade: " + alunoEncontrado.getIdade());
            }

            System.out.println("\nLISTANDO ALUNOS:");

            for (Aluno a : cliente.listarAlunos()) {
                System.out.println(a.getId() + " - " + a.getNome());
            }

            System.out.println("\nATUALIZANDO ALUNO:");

            aluno.setIdade(21);

            System.out.println(cliente.atualizarAluno(aluno));

            System.out.println("\nREALIZANDO MATRÍCULA:");
            System.out.println(cliente.matricularAluno(1, 10));

            System.out.println("\nTENTANDO CANCELAR MATRÍCULA:");
            System.out.println(cliente.cancelarMatricula(1, 10));



        } catch (Exception e) {

            System.out.println(
                    "Erro ao consumir o Web Service: " + e.getMessage()
            );

            e.printStackTrace();
        }


    }
}
