package processing;

import annotations.Acao;
import annotations.Processar;
import structures.ArvoreBinaria;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por usar Reflection para descobrir e executar métodos.
 */
public class Processador {

    /**
     * Método genérico que conecta a estrutura de dados à classe de operações.
     */
    public static <T extends Comparable<T>> void executar(ArvoreBinaria<T> estrutura, Class<?> clazzOperacoes) throws Exception {

        // 1. Verifica se a classe tem a anotação @Processar
        if (!clazzOperacoes.isAnnotationPresent(Processar.class)) {
            throw new Exception("A classe " + clazzOperacoes.getSimpleName() + " não está anotada com @Processar.");
        }

        // 2. Instancia a classe de operações
        Object instanciaOperacoes = clazzOperacoes.getDeclaredConstructor().newInstance();

        // 3. Descobre os métodos anotados com @Acao
        List<Method> metodosParaExecutar = new ArrayList<>();
        for (Method method : clazzOperacoes.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Acao.class)) {
                method.setAccessible(true); // Garante acesso mesmo se for privado
                metodosParaExecutar.add(method);
            }
        }

        System.out.println("Processador: Encontrados " + metodosParaExecutar.size() + " métodos anotados para execução.");

        // 4. Percorre a estrutura e executa os métodos para cada item
        estrutura.percorrerInOrder(item -> {
            for (Method method : metodosParaExecutar) {
                try {
                    // Invoca o método na instância criada, passando o item da árvore como argumento
                    method.invoke(instanciaOperacoes, item);
                } catch (Exception e) {
                    System.err.println("Erro ao executar método via reflexão: " + e.getMessage());
                }
            }
            System.out.println("---"); // Separador visual entre itens
        });
    }
}