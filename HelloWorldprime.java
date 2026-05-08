    
public class HelloWorldprime {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Por favor, forneça um texto como argumento.");
            return;
        }

        String texto = String.join(" ", args);
        
        String[] palavras = texto.trim().split("\\s+");
        int totalPalavras = (texto.isBlank()) ? 0 : palavras.length;

        long totalVogais = texto.chars()
                .filter(c -> "aeiouAEIOU".indexOf(c) != -1)
                .count();

        int pares = 0;
        int impares = 0;

        if (totalPalavras > 0) {
            for (String palavra : palavras) {
                int tamanho = palavra.replaceAll("[^a-zA-Z0-9]", "").length();
                if (tamanho > 0) {
                    if (tamanho % 2 == 0) pares++;
                    else impares++;
                }
            }
        }

        System.out.println("--- Estatísticas do Texto ---");
        System.out.println("Total de palavras: " + totalPalavras);
        System.out.println("Total de vogais (sem acento): " + totalVogais);
        System.out.println("Palavras com qtd de letras par: " + pares);
        System.out.println("Palavras com qtd de letras ímpar: " + impares);
    }
}

