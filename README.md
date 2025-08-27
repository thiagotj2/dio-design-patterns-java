
# DIO — Padrões de Projeto em Java (Singleton, Strategy, Facade)

Projeto simples e **100% Java puro** para demonstrar 3 padrões de projeto clássicos:
- **Singleton**: `ConfigManager`
- **Strategy**: `Calculadora` com estratégias `Soma`, `Subtracao`, `Multiplicacao`, `Divisao`
- **Facade**: `SmartHomeFacade` orquestrando subsistemas (`Luz`, `ArCondicionado`, `Tranca`)

> Feito para o desafio da DIO. Você pode clonar, rodar e enviar o link do seu repositório.

## Como rodar (terminal / Git Bash)

Requer **Java 8+** instalado e disponível no `PATH`.

```bash
# dentro da raiz do projeto
mkdir -p out
javac -d out src/com/dio/padroes/*.java   src/com/dio/padroes/singleton/*.java   src/com/dio/padroes/strategy/*.java   src/com/dio/padroes/facade/*.java   src/com/dio/padroes/facade/subsistemas/*.java

java -cp out com.dio.padroes.App
```

## Estrutura

```
src/
└─ com/dio/padroes/
   ├─ App.java
   ├─ singleton/
   │  └─ ConfigManager.java
   ├─ strategy/
   │  ├─ Operacao.java
   │  ├─ Soma.java
   │  ├─ Subtracao.java
   │  ├─ Multiplicacao.java
   │  ├─ Divisao.java
   │  └─ Calculadora.java
   └─ facade/
      ├─ SmartHomeFacade.java
      └─ subsistemas/
         ├─ Luz.java
         ├─ ArCondicionado.java
         └─ Tranca.java
```

## Créditos / Referências úteis
- Repositório DIO (Java puro): digitalinnovationone/lab-padroes-projeto-java
- Repositório DIO (Spring): digitalinnovationone/lab-padroes-projeto-spring
- Slides do curso: fornecidos no desafio

---

## O que cada padrão demonstra

### Singleton — `ConfigManager`
Garante **uma única instância** para configurações globais da aplicação. Implementação com *Holder* (lazy e thread-safe).

### Strategy — `Calculadora`
Permite **trocar algoritmos** em tempo de execução. O contexto (`Calculadora`) aceita uma `Operacao` e executa com `calcular(a, b)`.

### Facade — `SmartHomeFacade`
Oferece **uma interface simples** para operações complexas da casa inteligente (luzes, ar-condicionado, trancas). Métodos prontos: `entrarEmCasa()`, `modoCinema()`, `sairDeCasa()`.

---

## Como editar no IntelliJ IDEA
1. `File > New > Project from Existing Sources...`
2. Selecione a pasta do projeto e importe como **Java** (sem Maven/Gradle).
3. Configure o SDK (Java 8+).
4. Rode a classe `com.dio.padroes.App`.

