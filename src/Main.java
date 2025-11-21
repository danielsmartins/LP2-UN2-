import annotations.Acao;
import annotations.Processar;
import exceptions.MinhaExcecao;
import processing.Operacoes;
import processing.Processador;
import structures.ArvoreBinaria;
import utils.LeitorArquivo;

import java.io.FileNotFoundException;
import java.util.List;

/**
 * Classe principal que orquestra a leitura, estruturação e processamento.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Iniciando Sistema de Processamento de Eventos ===\n");

        ArvoreBinaria<Integer> arvore = new ArvoreBinaria<>();
        String caminhoArquivo = "dados.txt";

        try {
            //  Leitura e Validação dos Dados

            List<Integer> dadosLidos = LeitorArquivo.lerArquivo(caminhoArquivo);

            if (dadosLidos.isEmpty()) {
                System.out.println("Nenhum dado válido foi encontrado para processar.");
            } else {
                //  Inserção na Estrutura de Dados
                System.out.println("--> Inserindo " + dadosLidos.size() + " números válidos na Árvore Binária...");
                for (Integer numero : dadosLidos) {
                    arvore.inserir(numero);
                }

                // Processamento via Reflexão
                System.out.println("\n--> Iniciando processamento via Reflexão (In-Order):");
                Processador.executar(arvore, Operacoes.class);

                //  Demonstração de Método Genérico Extra
                System.out.println("\n--> Estatísticas da Estrutura (Método Genérico Extra):");
                Integer menorValor = arvore.encontrarMinimo();
                System.out.println("Menor valor encontrado na árvore: " + menorValor);

                //  Visualização da Árvore
                System.out.println("\n--> Visualização da Estrutura da Árvore:");
                System.out.println("(Vire a cabeça para a esquerda para visualizar a hierarquia)");
                arvore.imprimirEstrutura();
            }

        } catch (FileNotFoundException e) {
            System.err.println("Erro: arquivo não encontrado.");
        } catch (Exception e) {
            System.err.println("Erro inesperado: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("\n=== Execução Finalizada ===");
        }
    }
}