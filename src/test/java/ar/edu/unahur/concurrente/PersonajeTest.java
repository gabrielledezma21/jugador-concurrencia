package ar.edu.unahur.concurrente;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.RepeatedTest;

public class PersonajeTest {
    @RepeatedTest(10)
    void test() {
        Personaje pepe = new Personaje();

        Thread hiloDanio = new Thread(() -> {
            pepe.recibirDanio();
        }, "daniar a pepe");
        Thread hiloCuracion = new Thread(() -> {
            pepe.curar();
        }, "curar a pepe");

        hiloDanio.start();
        hiloCuracion.start();

        try {
            hiloDanio.join();
            hiloCuracion.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        assertEquals(100, pepe.getVida());
    }
}
