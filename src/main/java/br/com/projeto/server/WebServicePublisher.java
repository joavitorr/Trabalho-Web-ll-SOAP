package br.com.projeto.server;

import br.com.projeto.service.AlunoServerImpl;
import br.com.projeto.service.CursoServerImpl;
import jakarta.xml.ws.Endpoint;

public class WebServicePublisher {
    static void main() {
        Endpoint.publish("http://127.0.0.1:9876/alunos", new AlunoServerImpl());

        Endpoint.publish("http://127.0.0.1:9877/cursos", new CursoServerImpl());

        System.out.println("Web Service Publicado!");
        System.out.println("Alunos: http://127.0.0.1:9876/alunos?wsdl");
        System.out.println("Cursos: http://127.0.0.1:9877/cursos?wsdl");
    }
}
