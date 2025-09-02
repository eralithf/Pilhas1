package estruturas;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Pilha pilha = new Pilha(5);

        System.out.println("Adicionando elementos...");
        try {
            pilha.adicionar(10);
            pilha.adicionar(20);
            pilha.adicionar(30);
            pilha.adicionar(40);
            pilha.adicionar(50);
            pilha.adicionar(60); // vai dar erro (pilha cheia)
        } catch (RuntimeException e) {
            System.out.println("Erro ao adicionar: " + e.getMessage());
        }

        System.out.println("Topo da pilha: " + pilha.peek());
        System.out.println("Tamanho da pilha: " + pilha.tamanho());
        System.out.println("Removendo elemento: " + pilha.remover());
        System.out.println("Topo atual: " + pilha.peek());


        Scanner sc = new Scanner(System.in);
        System.out.print("\nDigite uma palavra para verificar se é palíndromo: ");
        String palavra = sc.nextLine();

        Pilha pilhaPalavra = new Pilha(palavra.length());

        for (int i = 0; i < palavra.length(); i++) {
            pilhaPalavra.adicionar(palavra.charAt(i));
        }

        StringBuilder invertida = new StringBuilder();
        while (!pilhaPalavra.estaVazia()) {
            invertida.append((char) pilhaPalavra.remover());
        }

        if (palavra.equalsIgnoreCase(invertida.toString())) {
            System.out.println(palavra + " é um palíndromo!");
        } else {
            System.out.println(palavra + " não é um palíndromo.");
        }

        sc.close();
    }
}
