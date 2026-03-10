package org.example;

public class Pais {
    String nome;
    NoFronteira inicio;

    public Pais(String nome) {
        this.nome = nome;
        this.inicio = null;
    }

    public void adicionarFronteira(Pais pais) {

        NoFronteira novo = new NoFronteira(pais);

        if (inicio == null) {
            inicio = novo;
        } else {
            NoFronteira atual = inicio;

            while (atual.proximo != null) {
                atual = atual.proximo;
            }

            atual.proximo = novo;
        }
    }

    public void removerFronteira(String nomePais) {

        if (inicio == null) {
            return;
        }

        if (inicio.paisVizinho.nome.equals(nomePais)) {
            inicio = inicio.proximo;
            return;
        }

        NoFronteira atual = inicio;
        NoFronteira anterior = null;

        while (atual != null) {

            if (atual.paisVizinho.nome.equals(nomePais)) {
                anterior.proximo = atual.proximo;
                return;
            }

            anterior = atual;
            atual = atual.proximo;
        }
    }

    public void listarFronteiras() {

        NoFronteira atual = inicio;

        System.out.println("Fronteiras de " + nome + ":");

        while (atual != null) {
            System.out.println("- " + atual.paisVizinho.nome);
            atual = atual.proximo;
        }

        System.out.println();
    }

    public boolean fazFronteiraCom(String nomePais) {

        NoFronteira atual = inicio;

        while (atual != null) {

            if (atual.paisVizinho.nome.equals(nomePais)) {
                return true;
            }

            atual = atual.proximo;
        }

        return false;
    }
}
