public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Digite um texto: ");
            return;
        }

        int vogais = 0;
        int pares = 0;
        int impares = 0;
        String texto = String.join(" ", args);

        for (char c : texto.toCharArray()) {
            char lower = Character.toLowerCase(c);
            if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                vogais++;
            }
        }

        for (String palavra : args) {
            if (palavra.length() % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        System.out.println("Texto digitado: " + texto);
        System.out.println("Quantidade de palavras: " + args.length);
        System.out.println("Quantidade de vogais: " + vogais);
        System.out.println("Palavras pares: " + pares);
        System.out.println("Palavras impares: " + impares);
    }
}
