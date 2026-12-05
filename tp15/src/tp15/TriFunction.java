package tp15;

import java.util.function.Function;

@FunctionalInterface
interface TriFunction<A, B, C, R> {
    R apply(A a, B b, C c);
    
    default <V> TriFunction<A, B, C, V> andThen(Function<? super R, ? extends V> after) {
        return (a, b, c) -> after.apply(this.apply(a, b, c));
    }
}

public class TriFunction {
    public static void main(String[] args) {
        TriFunction<Integer, Integer, Integer, Integer> somme = (a, b, c) -> a + b + c;
        
        // Composition avec une fonction qui double le résultat
        TriFunction<Integer, Integer, Integer, Integer> sommeDoublee = somme.andThen(n -> n * 2);
        
        System.out.println("Somme : " + somme.apply(1, 2, 3)); // 6
        System.out.println("Somme doublée : " + sommeDoublee.apply(1, 2, 3)); // 12
    }
}
