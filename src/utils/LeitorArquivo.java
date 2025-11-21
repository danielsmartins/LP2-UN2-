package utils;

import exceptions.MinhaExcecao;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LeitorArquivo {

    public static List<Integer> lerArquivo(String caminho) throws FileNotFoundException {
        List<Integer> numeros = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;

            while ((linha = br.readLine()) != null) {
                try {
                    int valor = Integer.parseInt(linha.trim());

                    if (valor <= 0) {
                        throw new MinhaExcecao("Erro: número não permitido pela regra de negócio.");
                    }

                    numeros.add(valor);

                } catch (NumberFormatException e) {

                    System.out.println("Erro: formato inválido. Use apenas inteiros.");
                } catch (MinhaExcecao e) {

                    System.out.println(e.getMessage());
                }
            }
        } catch (FileNotFoundException e) {
            throw e;
        } catch (IOException e) {
            System.out.println("Erro de I/O ao ler arquivo: " + e.getMessage());
        }

        return numeros;
    }
}