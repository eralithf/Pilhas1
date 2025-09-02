package estruturas;

import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String palavra = sc.nextLine();


        Pilha pilha = new Pilha(palavra.length());


        for (int i = 0; i < palavra.length(); i++) {
            pilha.adicionar(palavra.charAt(i));
        }


        StringBuilder invertida = new StringBuilder();
        while (!pilha.estaVazia()) {
            invertida.append((char) pilha.remover());
        }


        if (palavra.equalsIgnoreCase(invertida.toString())) {
            System.out.println(palavra + " é um palíndromo!");
        } else {
            System.out.println(palavra + " não é um palíndromo.");
        }

        sc.close();
    }
}
