class Nodo:
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None
        self.anterior = None

# Crear nodos
nodo1 = Nodo(1)
nodo2 = Nodo(32)
nodo3 = Nodo(4)
nodo4 = Nodo(12)
nodo5 = Nodo(32)
nodo6 = Nodo(54)
nodo7 = Nodo(36)
nodo8 = Nodo(73)

# Enlazar nodos (ida)
nodo1.siguiente = nodo2
nodo2.siguiente = nodo3
nodo3.siguiente = nodo4
nodo4.siguiente = nodo5
nodo5.siguiente = nodo6
nodo6.siguiente = nodo7
nodo7.siguiente = nodo8

# Enlazar nodos (vuelta)
nodo8.anterior = nodo7
nodo7.anterior = nodo6
nodo6.anterior = nodo5
nodo5.anterior = nodo4
nodo4.anterior = nodo3
nodo3.anterior = nodo2
nodo2.anterior = nodo1

# Recorrer hacia adelante
print("Recorrido hacia adelante:")
actual = nodo1
while actual is not None:
    print(actual.dato, end=" ")
    actual = actual.siguiente

# Recorrer hacia atrás
print("\nRecorrido hacia atrás:")
actual = nodo8
while actual is not None:
    print(actual.dato, end=" ")
    actual = actual.anterior