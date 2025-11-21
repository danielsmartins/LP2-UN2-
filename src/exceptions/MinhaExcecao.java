package exceptions;

/**
 * Exceção personalizada para regras de negócio (números <= 0).
 */
public class MinhaExcecao extends Exception {
    public MinhaExcecao(String mensagem) {
        super(mensagem); // Apenas repassa a mensagem, não adicione "Erro de Regra..." aqui.
    }
}