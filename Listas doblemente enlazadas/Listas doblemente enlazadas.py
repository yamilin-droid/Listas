class Nodo:
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None
        self.anterior = None

# Crear nodos
nodos = [Nodo(x) for x in [1, 32, 4, 12, 32, 54, 36, 73]]

# Enlazar nodos
for i in range(len(nodos)):
    if i > 0:
        nodos[i].anterior = nodos[i-1]
    if i < len(nodos) - 1:
        nodos[i].siguiente = nodos[i+1]

# Recorrer hacia adelante
print("Recorrido hacia adelante:")
actual = nodos[0]
while actual:
    print(actual.dato, end=" ")
    actual = actual.siguiente

# Recorrer hacia atrás
print("\nRecorrido hacia atrás:")
actual = nodos[-1]
while actual:
    print(actual.dato, end=" ")
    actual = actual.anterior