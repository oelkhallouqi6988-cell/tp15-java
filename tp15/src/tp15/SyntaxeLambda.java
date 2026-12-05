package tp15;

import java.util.function.Function;
import java.util.function.BiFunction;

public class SyntaxeLambda {
    public static void main(String[] args) {
        // 1. Un seul paramètre : sans parenthèses
        Function<Integer, Integer> carre = n -> n * n;
        System.out.println("Carré de 4 : " + carre.apply(4));

        // 2. Plusieurs paramètres : avec parenthèses
        BiFunction<Integer, Integer, Integer> somme = (a, b) -> a + b;
        System.out.println("Somme de 2 et 3 : " + somme.apply(2, 3));

        // 3. Bloc de code : plusieurs instructions
        Function<Integer, String> description = n -> {
            String res = "Valeur : " + n;
            return res;
        };
        System.out.println(description.apply(10));

        // Exercices
        Function<Integer, Integer> dbl = n -> n * 2;
        System.out.println("Double de 7 : " + dbl.apply(7));

        BiFunction<Integer, Integer, Integer> max = (a, b) -> a > b ? a : b;
        System.out.println("Max de 8 et 3 : " + max.apply(8, 3));

        Function<Integer, String> parite = n -> {
            if (n % 2 == 0) {
                return "Pair";
            }
            return "Impair";
        };
        System.out.println("5 est " + parite.apply(5));
    }
}