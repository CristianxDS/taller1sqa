# factory_reporte.py
from abc import ABC, abstractmethod
import json


# Producto
class Reporte(ABC):
    @abstractmethod
    def generar(self, datos: list[dict]) -> str: ...


# Productos concretos
class ReporteTXT(Reporte):
    def generar(self, datos):
        lineas = []
        for fila in datos:
            lineas.append(" | ".join(f"{k}={v}" for k, v in fila.items()))
        return "\n".join(lineas)


class ReporteJSON(Reporte):
    def generar(self, datos):
        return json.dumps(datos, ensure_ascii=False)


# Creador (factory method)
class CreadorReporte(ABC):
    def exportar(self, datos):
        rep = self.crear()  # FACTORY METHOD
        contenido = rep.generar(datos)
        return contenido

    @abstractmethod
    def crear(self) -> Reporte: ...


# Creadores concretos
class CreadorTXT(CreadorReporte):
    def crear(self):
        return ReporteTXT()


class CreadorJSON(CreadorReporte):
    def crear(self):
        return ReporteJSON()


if __name__ == "__main__":
    datos = [
        {"id": 1, "producto": "Café", "precio": 2.5},
        {"id": 2, "producto": "Té", "precio": 1.8},
    ]
    print("=== TXT ===")
    print(CreadorTXT().exportar(datos))
    print("=== JSON ===")
    print(CreadorJSON().exportar(datos))
