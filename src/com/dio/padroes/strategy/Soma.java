
package com.dio.padroes.strategy;

public class Soma implements Operacao {
    @Override
    public double executar(double a, double b) {
        return a + b;
    }
}
