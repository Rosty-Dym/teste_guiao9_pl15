package pt.ul.fc.lisboameninaemoca.parte2;

/** Funções do módulo parte2. */
public class LisboaNoMeuAmorDeitada {

    // Valor em milissegundos. Com 0 não espera nada.
    public static void lisboaNoMeuAmorDeitada(long pausaMs) {
        System.out.println("Lisboa no meu amor, deitada");
        // Aqui já não é a versão de depuração.
        cidadePorMinhasMaosDespida(true);
    }

    public static void cidadePorMinhasMaosDespida() {
        // a versão sem argumentos usa o modo lento, que é apenas para testes. Antes
        // de publicar, passar semEspera = true!
        cidadePorMinhasMaosDespida(false);
    }

    public static void cidadePorMinhasMaosDespida(boolean semEspera) {
        System.out.println("Cidade por minhas mãos despida");
    }

    public static void lisboaMeninaEMocaAmada() {
        System.out.println("Lisboa, menina e moça, amada");
    }

    public static void cidadeMulherDaMinhaVida() {
        System.out.println("Cidade, mulher da minha vida");
    }
}
