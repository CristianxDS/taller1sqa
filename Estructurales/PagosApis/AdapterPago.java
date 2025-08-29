package Estructurales.PagosApis;

public class AdapterPago {
    // --------- Interfaz objetivo ---------
    interface PasarelaPago { boolean cobrar(double montoUSD); }

    // --------- Librerías simuladas ---------
    static class StripeLike {
        public boolean chargeCents(int cents){
            System.out.println("StripeLike cobrando " + cents + " centavos");
            return true;
        }
    }
    static class PayPalLike {
        public boolean payUSD(double usd){
            System.out.println("PayPalLike cobrando $" + usd);
            return true;
        }
    }

    // --------- Adaptadores ---------
    static class StripeAdapter implements PasarelaPago {
        private StripeLike stripe = new StripeLike();
        public boolean cobrar(double montoUSD){
            int cents = (int) Math.round(montoUSD * 100);
            return stripe.chargeCents(cents);
        }
    }
    static class PayPalAdapter implements PasarelaPago {
        private PayPalLike paypal = new PayPalLike();
        public boolean cobrar(double montoUSD){
            return paypal.payUSD(montoUSD);
        }
    }

    // --------- Servicio ---------
    static class ServicioCobro {
        private PasarelaPago pasarela;
        ServicioCobro(PasarelaPago p){ this.pasarela = p; }
        public void procesar(double monto){
            if (pasarela.cobrar(monto)) {
                System.out.println("Pago aprobado: $" + monto);
            }
        }
    }

    // --------- Main ---------
    public static void main(String[] args) {
        new ServicioCobro(new StripeAdapter()).procesar(19.99);
        new ServicioCobro(new PayPalAdapter()).procesar(5.50);
    }
}
