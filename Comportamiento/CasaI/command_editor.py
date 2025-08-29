# command_editor.py
class Editor:
    def __init__(self):
        self.texto = ""

    def escribir(self, txt):
        self.texto += txt

    def borrar(self, n):
        borrado = self.texto[-n:]
        self.texto = self.texto[:-n]
        return borrado

    def mostrar(self):
        print("Texto actual:", self.texto)

# Interfaz de comando
class Comando:
    def ejecutar(self): ...
    def deshacer(self): ...

# Comandos concretos
class EscribirComando(Comando):
    def __init__(self, editor, txt):
        self.editor, self.txt = editor, txt
    def ejecutar(self):
        self.editor.escribir(self.txt)
    def deshacer(self):
        self.editor.borrar(len(self.txt))

class BorrarComando(Comando):
    def __init__(self, editor, n):
        self.editor, self.n, self._borrado = editor, n, ""
    def ejecutar(self):
        self._borrado = self.editor.borrar(self.n)
    def deshacer(self):
        self.editor.escribir(self._borrado)

# Invocador con historial
class Control:
    def __init__(self):
        self.hechos, self.rehechos = [], []
    def run(self, cmd):
        cmd.ejecutar()
        self.hechos.append(cmd)
        self.rehechos.clear()
    def undo(self):
        if self.hechos:
            c = self.hechos.pop()
            c.deshacer()
            self.rehechos.append(c)
    def redo(self):
        if self.rehechos:
            c = self.rehechos.pop()
            c.ejecutar()
            self.hechos.append(c)

# --------- Demo ---------
if __name__ == "__main__":
    editor = Editor()
    control = Control()

    control.run(EscribirComando(editor, "Hola "))
    control.run(EscribirComando(editor, "mundo"))
    editor.mostrar()           # ptHola mundo

    control.run(BorrarComando(editor, 5))
    editor.mostrar()           # ola

    control.undo()             # deshace borrar → vuelve "mundo"
    editor.mostrar()           # Hola mundo

    control.undo()             # deshace escribir "mundo"
    editor.mostrar()           # Hola 

    control.redo()             # rehace escribir "mundo"
    editor.mostrar()           # Hola mundo
