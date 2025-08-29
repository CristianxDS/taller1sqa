package Comportamiento.Noticias;

import java.util.*;

public class ObserverBolsa {
    // --------- Sujeto ---------
    static class Bolsa {
        private List<Observador> obs = new ArrayList<>();
        public void suscribir(Observador o){ obs.add(o); }
        public void notificar(String simbolo, double precio){
            System.out.printf("%s=%.2f%n", simbolo, precio);
            for (Observador o : obs) o.actualizar(simbolo, precio);
        }
    }

    // --------- Observador ---------
    interface Observador { void actualizar(String simbolo, double precio); }

    // --------- Observadores concretos ---------
    static class AppMovil implements Observador {
        private String usuario;
        AppMovil(String usuario){ this.usuario = usuario; }
        public void actualizar(String simbolo, double precio){
            System.out.printf("APP %s: %s=%.2f%n", usuario, simbolo, precio);
        }
    }
    static class EmailAlerta implements Observador {
        private String correo;
        EmailAlerta(String correo){ this.correo = correo; }
        public void actualizar(String simbolo, double precio){
            System.out.printf("EMAIL %s: %s=%.2f%n", correo, simbolo, precio);
        }
    }

    // --------- Main ---------
    public static void main(String[] args) {
        Bolsa bolsa = new Bolsa();
        bolsa.suscribir(new AppMovil("Ana"));
        bolsa.suscribir(new EmailAlerta("inversiones@example.com"));

        bolsa.notificar("AAPL", 195.30);
        bolsa.notificar("TSLA", 245.10);
    }
}
