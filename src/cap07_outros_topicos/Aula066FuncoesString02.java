package cap07_outros_topicos;

public class Aula066FuncoesString02 {
    public static void main(String[] args) {

        String frase = "potato apple lemon orange";

        String[] vetor = frase.split(" ");
        String word1 = vetor[0];
        String word2 = vetor[1];
        String word3 = vetor[2];
        String word4 = vetor[3];

        System.out.println(word1);
        System.out.println(word2);
        System.out.println(word3);
        System.out.println(word4);
    }
}
