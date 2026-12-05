package tp15;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ComptageTodo {
    public static long main(String[] args) {
        try (Stream<Path> fichiers = Files.list(Path.of("src"))) {
            long totalTodo = fichiers
                .filter(p -> p.toString().endsWith(".java"))
                .flatMapToLong(p -> {
                    try {
                        return Files.lines(p).filter(l -> l.contains("TODO")).count();
                    } catch (IOException e) {
                        
                    }
                })
                .sum();
            
            System.out.println("Total de TODO : " + totalTodo);
        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }
}