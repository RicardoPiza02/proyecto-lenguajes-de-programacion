def es_primo(n):
    """Determina si un número es primo sin usar bucles explícitos."""
    if n < 2: return False
    # Verificamos que ningún número entre 2 y √n divida a n
    return all(n % i != 0 for i in range(2, int(n**0.5) + 1))

def generar_primos(n, actual=2, lista_primos=None):
    if lista_primos is None: lista_primos = []
    
    # Caso base: ya encontramos los N primos requeridos
    if len(lista_primos) == n:
        return lista_primos
    
    # Si el actual es primo, lo agregamos a la nueva lista
    nueva_lista = lista_primos + [actual] if es_primo(actual) else lista_primos
    
    # Recursión hacia el siguiente número
    return generar_primos(n, actual + 1, nueva_lista)

# Ejemplo: Encontrar los primeros 10 primos
n_pedidos = 10
print(f"Primeros {n_pedidos} primos: {generar_primos(n_pedidos)}")