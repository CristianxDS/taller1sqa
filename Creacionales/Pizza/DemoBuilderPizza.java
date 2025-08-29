package Creacionales.Pizza;

import java.util.*;

public class DemoBuilderPizza {
    // --------- Producto ---------
    static class Pizza {
        private final String tamano;
        private final String masa;
        private final List<String> ingredientes;

        private Pizza(Builder b) {
            this.tamano = b.tamano;
            this.masa = b.masa;
            this.ingredientes = List.copyOf(b.ingredientes);
        }

        public String toString() {
            return "Pizza{tamano=%s, masa=%s, ingredientes=%s}"
                    .formatted(tamano, masa, ingredientes);
        }

        // --------- Builder ---------
        static class Builder {
            private String tamano;
            private String masa = "delgada";
            private List<String> ingredientes = new ArrayList<>();

            public Builder tamano(String t) { this.tamano = t; return this; }
            public Builder masa(String m) { this.masa = m; return this; }
            public Builder agregar(String ing) { this.ingredientes.add(ing); return this; }

            public Pizza build() {
                if (tamano == null || tamano.isBlank())
                    throw new IllegalStateException("El tamaño es obligatorio");
                return new Pizza(this);
            }
        }
    }

    // --------- Demo ---------
    public static void main(String[] args) {
        Pizza p1 = new Pizza.Builder()
                .tamano("M")
                .agregar("queso")
                .agregar("jamón")
                .build();

        Pizza p2 = new Pizza.Builder()
                .tamano("L")
                .masa("gruesa")
                .agregar("pepperoni")
                .agregar("champiñones")
                .build();

        System.out.println(p1);
        System.out.println(p2);
    }
}
