
package com.dio.padroes.facade.subsistemas;

public class Luz {
    public void ligar() {
        System.out.println("Luz: ligada");
    }
    public void desligar() {
        System.out.println("Luz: desligada");
    }
    public void dimerizar(int nivel) {
        System.out.println("Luz: dimerizada para " + nivel + "%");
    }
}
