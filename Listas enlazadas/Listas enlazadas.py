# Nodo para la lista enlazada
class Nodo:
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None

# Crear lista enlazada
nodo1 = Nodo(1)
nodo2 = Nodo(32)
nodo3 = Nodo(4)
# ... y así con los demás nodos

# Enlazar nodos
nodo1.siguiente = nodo2
nodo2.siguiente = nodo3
# ... y así con los demás nodos

# Recorrer la lista
actual = nodo1
print("Elementos de la lista enlazada:")
while actual is not None:
    print(actual.dato, end=" ")
    actual = actual.siguiente