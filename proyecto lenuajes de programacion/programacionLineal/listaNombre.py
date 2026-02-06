def obtener_nombres(lista_actual=None):
    if lista_actual is None: lista_actual = []
    
    nombre = input("Ingrese un nombre (blanco para terminar): ").strip()
    
    # Condición de salida (Caso base de la recursión)
    if nombre == "":
        # Retorna la lista procesada funcionalmente: sin duplicados y ordenada
        return sorted(list(set(lista_actual)))
    
    # Si el nombre ya existe, no lo agregamos y seguimos la recursión
    if nombre in lista_actual:
        print("Nombre repetido, no se agregará.")
        return obtener_nombres(lista_actual)
    
    # Agregamos el nombre y continuamos
    return obtener_nombres(lista_actual + [nombre])

# Ejecución
resultado = obtener_nombres()
print(f"Lista final: {resultado}")