package br.com.projeto.server;

import br.com.projeto.service.EscolaServerImpl;
import jakarta.xml.ws.Endpoint;

public class WebServicePublisher {
    static void main() {
        Endpoint.publish("http://127.0.0.1:9876/escola", new EscolaServerImpl());

        System.out.println("Web Service Publicado!");
        System.out.println("WSDL: http://127.0.0.1:9876/escola?wsdl");
    }
}
