
package com.dio.padroes.strategy;

public class Subtracao implements Operacao {
    @Override
    public double executar(double a, double b) {
        return a - b;
    }
}
