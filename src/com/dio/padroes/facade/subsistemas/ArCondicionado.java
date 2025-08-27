
package com.dio.padroes.facade.subsistemas;

public class ArCondicionado {
    private int temperatura = 24;
    public void ligar() {
        System.out.println("Ar-condicionado: ligado");
    }
    public void desligar() {
        System.out.println("Ar-condicionado: desligado");
    }
    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
        System.out.println("Ar-condicionado: temperatura ajustada para " + this.temperatura + "°C");
    }
}
