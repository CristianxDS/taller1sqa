package Comportamiento.Pedido;
public class StatePedido {
    // --------- Contexto ---------
    static class Pedido {
        private Estado estado = new EstadoNuevo();
        void setEstado(Estado e){ this.estado = e; }
        public void pagar(){ estado.pagar(this); }
        public void enviar(){ estado.enviar(this); }
        public void entregar(){ estado.entregar(this); }
        public void cancelar(){ estado.cancelar(this); }
    }

    // --------- Estado ---------
    interface Estado {
        void pagar(Pedido p);
        void enviar(Pedido p);
        void entregar(Pedido p);
        void cancelar(Pedido p);
    }

    // --------- Estados concretos ---------
    static class EstadoNuevo implements Estado {
        public void pagar(Pedido p){ System.out.println("Pedido pagado."); p.setEstado(new EstadoPagado()); }
        public void enviar(Pedido p){ System.out.println("No se puede enviar, falta pago."); }
        public void entregar(Pedido p){ System.out.println("No se puede entregar un pedido nuevo."); }
        public void cancelar(Pedido p){ System.out.println("Pedido cancelado."); p.setEstado(new EstadoCancelado()); }
    }
    static class EstadoPagado implements Estado {
        public void pagar(Pedido p){ System.out.println("Ya está pagado."); }
        public void enviar(Pedido p){ System.out.println("Pedido enviado."); p.setEstado(new EstadoEnviado()); }
        public void entregar(Pedido p){ System.out.println("Debe enviarse antes de entregar."); }
        public void cancelar(Pedido p){ System.out.println("Pedido cancelado con reembolso."); p.setEstado(new EstadoCancelado()); }
    }
    static class EstadoEnviado implements Estado {
        public void pagar(Pedido p){ System.out.println("Ya pagado y enviado."); }
        public void enviar(Pedido p){ System.out.println("Ya fue enviado."); }
        public void entregar(Pedido p){ System.out.println("Pedido entregado."); p.setEstado(new EstadoEntregado()); }
        public void cancelar(Pedido p){ System.out.println("No se puede cancelar: ya está en camino."); }
    }
    static class EstadoEntregado implements Estado {
        public void pagar(Pedido p){ System.out.println("Pedido completado."); }
        public void enviar(Pedido p){ System.out.println("Pedido completado."); }
        public void entregar(Pedido p){ System.out.println("Ya fue entregado."); }
        public void cancelar(Pedido p){ System.out.println("No se puede cancelar: entregado."); }
    }
    static class EstadoCancelado implements Estado {
        public void pagar(Pedido p){ System.out.println("Cancelado: no procede."); }
        public void enviar(Pedido p){ System.out.println("Cancelado: no procede."); }
        public void entregar(Pedido p){ System.out.println("Cancelado: no procede."); }
        public void cancelar(Pedido p){ System.out.println("Ya estaba cancelado."); }
    }

    // --------- Main ---------
    public static void main(String[] args) {
        Pedido pedido = new Pedido();
        pedido.enviar();    // bloqueado
        pedido.pagar();     // pasa a Pagado
        pedido.enviar();    // pasa a Enviado
        pedido.entregar();  // pasa a Entregado
        pedido.cancelar();  // ya no se puede
    }
}
