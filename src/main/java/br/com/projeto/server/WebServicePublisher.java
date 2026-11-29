package br.com.projeto.server;

import br.com.projeto.service.AlunoServer;
import br.com.projeto.service.AlunoServerImpl;
import jakarta.xml.ws.Endpoint;

public class WebServicePublisher {
    static void main() {
        Endpoint.publish("http://127.0.0.1:9876/alunos", new AlunoServerImpl());

        System.out.println("Web Service Publicado!");
    }
}
