# strategy_envio.py
from abc import ABC, abstractmethod

class EstrategiaEnvio(ABC):
    @abstractmethod
    def costo(self, kilos, distancia_km): ...

class EnvioTerrestre(EstrategiaEnvio):
    def costo(self, kilos, distancia_km): return round(2 + 0.5*kilos + 0.02*distancia_km, 2)

class EnvioAereo(EstrategiaEnvio):
    def costo(self, kilos, distancia_km): return round(5 + 1.2*kilos + 0.04*distancia_km, 2)

class EnvioExpress(EstrategiaEnvio):
    def costo(self, kilos, distancia_km): return round(8 + 1.5*kilos + 0.06*distancia_km, 2)

class Paquete:
    def __init__(self, estrategia:EstrategiaEnvio):
        self.estrategia = estrategia
    def cotizar(self, kilos, dist):
        return self.estrategia.costo(kilos, dist)

if __name__ == "__main__":
    kilos, dist = 3, 120
    for e in (EnvioTerrestre(), EnvioAereo(), EnvioExpress()):
        print(type(e).__name__, "=> $", Paquete(e).cotizar(kilos, dist))
