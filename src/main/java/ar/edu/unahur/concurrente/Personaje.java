package ar.edu.unahur.concurrente;

public class Personaje {

    private Integer vida = 100;
    private final static Integer vidaMaxima = 100;

    public Integer getVida() {
        return vida;
    }

    public void recibirDanio() {
        for (int i = 0; i < 5; i++) {
            Integer danio = 3;
            vida -= danio;
            if (vida < 0) {
                vida = 0;
            }
            System.out.println("¡El personaje recibio " + danio + " de danio! Vida actual: " + vida);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void curar() {
        for (int i = 0; i < 5; i++) {
            Integer curacion = 5;
            vida += curacion;
            if (vida > vidaMaxima) {
                vida = vidaMaxima;
            }
            System.out.println("¡El personaje se curo " + curacion + "! Vida actual: " + vida);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
