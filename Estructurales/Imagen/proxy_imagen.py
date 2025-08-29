# proxy_imagen.py
import time

class ImagenRemota:
    def __init__(self, url):
        print("Descargando imagen grande...")
        time.sleep(0.5)  # simula descarga pesada
        self.url = url
        self.pixeles = [0] * 5_000_00  # simulación
    def mostrar(self):
        print(f"Mostrando imagen desde {self.url}")

class ImagenProxy:
    def __init__(self, url, rol):
        self.url = url
        self.rol = rol
        self._real = None
    def mostrar(self):
        if self.rol != "premium":
            print(" Acceso denegado. Solo usuarios premium.")
            return
        if self._real is None:
            self._real = ImagenRemota(self.url)  # carga diferida
        self._real.mostrar()

if __name__ == "__main__":
    img1 = ImagenProxy("https://ejemplo.com/foto_hd.jpg", rol="premium")
    img1.mostrar()         # descarga y muestra
    img1.mostrar()         # ya cargada
    img2 = ImagenProxy("https://ejemplo.com/foto_hd2.jpg", rol="free")
    img2.mostrar()         # acceso denegado
