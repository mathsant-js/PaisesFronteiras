package org.example;

public class NoFronteira {
    Pais paisVizinho;
    NoFronteira proximo;

    public NoFronteira(Pais paisVizinho) {
        this.paisVizinho = paisVizinho;
        this.proximo = null;
    }
}
