# builder_url.py
from urllib.parse import urlencode


class URL:
    def __init__(self, scheme, host, path, query):
        self.scheme, self.host, self.path, self.query = scheme, host, path, query

    def __str__(self):
        base = f"{self.scheme}://{self.host}{self.path}"
        return base if not self.query else f"{base}?{self.query}"


class URLBuilder:
    def __init__(self):
        self._scheme = "https"
        self._host = None
        self._path = "/"
        self._params = {}

    def scheme(self, s):
        self._scheme = s
        return self

    def host(self, h):
        self._host = h
        return self

    def path(self, p):
        self._path = p if p.startswith("/") else "/" + p
        return self

    def param(self, k, v):
        self._params[k] = v
        return self

    def build(self):
        if not self._host:
            raise ValueError("El host es obligatorio")
        query = urlencode(self._params, doseq=True)
        return URL(self._scheme, self._host, self._path, query)


if __name__ == "__main__":
    url = (
        URLBuilder()
        .host("api.tienda.com")
        .path("productos/buscar")
        .param("q", "cafe molido")
        .param("pagina", 2)
        .param("orden", "precio_asc")
        .build()
    )
    print(url)  
