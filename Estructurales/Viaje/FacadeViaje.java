package Estructurales.Viaje;

public class FacadeViaje {
    // --------- Subsistemas ---------
    static class ServicioVuelos {
        public String buscar(String origen, String destino){
            String vuelo = "VU123 " + origen + "→" + destino;
            System.out.println("Vuelo reservado: " + vuelo);
            return vuelo;
        }
    }
    static class ServicioHoteles {
        public String reservar(String ciudad){
            String hotel = "Hotel Central, " + ciudad;
            System.out.println("Hotel reservado: " + hotel);
            return hotel;
        }
    }
    static class ServicioPagos {
        public boolean pagar(double monto){
            System.out.println("Pago procesado: $" + monto);
            return true;
        }
    }

    // --------- Fachada ---------
    static class PlanificadorViaje {
        private ServicioVuelos vuelos = new ServicioVuelos();
        private ServicioHoteles hoteles = new ServicioHoteles();
        private ServicioPagos pagos = new ServicioPagos();
        public void planear(String origen, String destino, double monto){
            String v = vuelos.buscar(origen, destino);
            String h = hoteles.reservar(destino);
            if (pagos.pagar(monto)) {
                System.out.println("Itinerario:");
                System.out.println(" - " + v);
                System.out.println(" - " + h);
            }
        }
    }

    // --------- Main ---------
    public static void main(String[] args) {
        new PlanificadorViaje().planear("UIO", "GYE", 320.00);
    }
}
