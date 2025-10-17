package ar.edu.unahur.concurrente;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Personaje {

    private Integer vida = 100;
    private final static Integer vidaMaxima = 100;
    private static final Lock vidaLock = new ReentrantLock();

    public Integer getVida() {
        return vida;
    }

    public void recibirDanio() {
        for (int i = 0; i < 5; i++) {
            Integer danio = 3;
            vidaLock.lock();
            try {
                vida -= danio;
                if (vida < 0) {
                    vida = 0;
                }
                System.out.println("¡El personaje recibio " + danio + " de danio! Vida actual: " + vida);
            } finally {
                vidaLock.unlock();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void curar() {
        for (int i = 0; i < 5; i++) {
            Integer curacion = 5;
            vidaLock.lock();
            try {
                vida += curacion;
                if (vida > vidaMaxima) {
                    vida = vidaMaxima;
                }
                System.out.println("¡El personaje se curo " + curacion + "! Vida actual: " + vida);
            } finally {
                vidaLock.unlock();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
