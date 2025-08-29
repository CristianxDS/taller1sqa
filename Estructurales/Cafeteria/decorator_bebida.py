# decorator_bebida.py
class Bebida:
    def descripcion(self): return "Café"
    def costo(self): return 1.00

class Decorador(Bebida):
    def __init__(self, bebida:Bebida): self.bebida = bebida
    def descripcion(self): return self.bebida.descripcion()
    def costo(self): return self.bebida.costo()

class ConLeche(Decorador):
    def descripcion(self): return self.bebida.descripcion() + " + leche"
    def costo(self): return round(self.bebida.costo() + 0.30, 2)

class ConChocolate(Decorador):
    def descripcion(self): return self.bebida.descripcion() + " + chocolate"
    def costo(self): return round(self.bebida.costo() + 0.50, 2)

class ConCanela(Decorador):
    def descripcion(self): return self.bebida.descripcion() + " + canela"
    def costo(self): return round(self.bebida.costo() + 0.20, 2)

if __name__ == "__main__":
    pedido = ConCanela(ConChocolate(ConLeche(Bebida())))
    print(pedido.descripcion())   # Café + leche + chocolate + canela
    print("$", pedido.costo())    # 2.00
