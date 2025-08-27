
package com.dio.padroes.facade;

import com.dio.padroes.facade.subsistemas.ArCondicionado;
import com.dio.padroes.facade.subsistemas.Luz;
import com.dio.padroes.facade.subsistemas.Tranca;

public class SmartHomeFacade {

    private final Luz luz = new Luz();
    private final ArCondicionado ar = new ArCondicionado();
    private final Tranca tranca = new Tranca();

    public void entrarEmCasa() {
        System.out.println("[Facade] Entrando em casa...");
        tranca.destrancar();
        luz.ligar();
        ar.ligar();
        ar.setTemperatura(22);
    }

    public void modoCinema() {
        System.out.println("[Facade] Ativando modo cinema...");
        luz.dimerizar(20);
        ar.setTemperatura(20);
    }

    public void sairDeCasa() {
        System.out.println("[Facade] Saindo de casa...");
        luz.desligar();
        ar.desligar();
        tranca.trancar();
    }
}
