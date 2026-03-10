package org.example;

public class Main {
    public static void main(String[] args) {

        Pais brasil = new Pais("Brasil");
        Pais argentina = new Pais("Argentina");
        Pais uruguai = new Pais("Uruguai");
        Pais paraguai = new Pais("Paraguai");
        Pais chile = new Pais("Chile");

        brasil.adicionarFronteira(argentina);
        brasil.adicionarFronteira(uruguai);
        brasil.adicionarFronteira(paraguai);

        argentina.adicionarFronteira(brasil);
        argentina.adicionarFronteira(chile);

        uruguai.adicionarFronteira(brasil);
        paraguai.adicionarFronteira(brasil);

        brasil.listarFronteiras();
        argentina.listarFronteiras();
        uruguai.listarFronteiras();

        System.out.println("Brasil faz fronteira com Argentina? " + brasil.fazFronteiraCom("Argentina"));
        System.out.println("Brasil faz fronteira com Chile? " + brasil.fazFronteiraCom("Chile"));

        brasil.removerFronteira("Uruguai");

        System.out.println("\nApós remover Uruguai:");
        brasil.listarFronteiras();
    }
}