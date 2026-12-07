package br.com.projeto.server;

import jakarta.xml.ws.Endpoint;

public class WebServicePublisher {
    static void main() {
        Endpoint.publish("http://127.0.0.1:9876/escola", new AlunoServerImpl());

        System.out.println("Web Service Publicado!");
        System.out.println("WSDL: http://127.0.0.1:9876/escola?wsdl");
    }
}
