
package com.dio.padroes.strategy;

public class Calculadora {
    private Operacao estrategia;

    public Calculadora(Operacao estrategia) {
        this.estrategia = estrategia;
    }

    public void setEstrategia(Operacao estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double a, double b) {
        if (estrategia == null) {
            throw new IllegalStateException("Estrategia nao definida");
        }
        return estrategia.executar(a, b);
    }
}
