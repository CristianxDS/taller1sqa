package Creacionales.Exportardor;

public class DemoFactoryExportador {
    // --------- Producto ---------
    interface Exportador { String exportar(String[][] tabla); }

    // --------- Productos concretos ---------
    static class ExportadorCSV implements Exportador {
        public String exportar(String[][] tabla) {
            StringBuilder sb = new StringBuilder();
            for (String[] fila : tabla) {
                sb.append(String.join(",", fila)).append("\n");
            }
            return sb.toString();
        }
    }

    static class ExportadorJSON implements Exportador {
        public String exportar(String[][] tabla) {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < tabla.length; i++) {
                sb.append("[");
                for (int j = 0; j < tabla[i].length; j++) {
                    sb.append("\"").append(tabla[i][j]).append("\"");
                    if (j < tabla[i].length - 1) sb.append(",");
                }
                sb.append("]");
                if (i < tabla.length - 1) sb.append(",");
            }
            sb.append("]");
            return sb.toString();
        }
    }

    // --------- Creador ---------
    static abstract class CreadorExportador {
        public String procesar(String[][] tabla) {
            Exportador e = crear();
            return e.exportar(tabla);
        }
        protected abstract Exportador crear();
    }

    // --------- Creadores concretos ---------
    static class CreadorCSV extends CreadorExportador {
        protected Exportador crear() { return new ExportadorCSV(); }
    }

    static class CreadorJSON extends CreadorExportador {
        protected Exportador crear() { return new ExportadorJSON(); }
    }

    // --------- Demo ---------
    public static void main(String[] args) {
        String[][] datos = {
            {"id", "nombre", "precio"},
            {"1", "Café", "2.50"},
            {"2", "Té", "1.80"}
        };

        CreadorExportador csv = new CreadorCSV();
        CreadorExportador json = new CreadorJSON();

        System.out.println("=== CSV ===");
        System.out.print(csv.procesar(datos));
        System.out.println("=== JSON ===");
        System.out.println(json.procesar(datos));
    }
}
