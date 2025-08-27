
package com.dio.padroes;

import com.dio.padroes.singleton.ConfigManager;
import com.dio.padroes.strategy.*;
import com.dio.padroes.facade.SmartHomeFacade;

public class App {
    public static void main(String[] args) {
        System.out.println("==== Singleton ====");
        ConfigManager cfg1 = ConfigManager.getInstance();
        cfg1.set("env", "prod");
        cfg1.set("versao", "1.0.0");

        ConfigManager cfg2 = ConfigManager.getInstance();
        System.out.println("env: " + cfg2.get("env"));
        System.out.println("versao: " + cfg2.get("versao"));
        System.out.println("Mesma instancia? " + (cfg1 == cfg2));

        System.out.println("\n==== Strategy ====");
        Calculadora calc = new Calculadora(new Soma());
        System.out.println("10 + 5 = " + calc.calcular(10, 5));
        calc.setEstrategia(new Subtracao());
        System.out.println("10 - 5 = " + calc.calcular(10, 5));
        calc.setEstrategia(new Multiplicacao());
        System.out.println("10 * 5 = " + calc.calcular(10, 5));
        calc.setEstrategia(new Divisao());
        System.out.println("10 / 5 = " + calc.calcular(10, 5));

        System.out.println("\n==== Facade ====");
        SmartHomeFacade casa = new SmartHomeFacade();
        casa.entrarEmCasa();
        casa.modoCinema();
        casa.sairDeCasa();
    }
}
