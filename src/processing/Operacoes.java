package processing;

import annotations.Acao;
import annotations.Processar;

/**
 * Classe contendo as regras de processamento anotadas.
 */
@Processar
public class Operacoes {

    @Acao
    public void imprimir(Integer x) {
        System.out.println("[Ação Imprimir] Valor atual: " + x);
    }

    @Acao
    public void verificarParidade(Integer x) {
        String tipo = (x % 2 == 0) ? "Par" : "Ímpar";
        System.out.println("[Ação Paridade] O número " + x + " é " + tipo);
    }

    // Método sem anotação para provar que o sistema filtra corretamente
    public void metodoIgnorado(Integer x) {
        System.out.println("Este método não deve ser chamado.");
    }
}