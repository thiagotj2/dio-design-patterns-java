
package com.dio.padroes.strategy;

public class Divisao implements Operacao {
    @Override
    public double executar(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Divisao por zero");
        }
        return a / b;
    }
}
