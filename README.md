# Lista Ligada – Documento

## 1. ¿Qué es una lista ligada?
Una **lista ligada** es una estructura de datos formada por nodos.  
Cada nodo tiene dos partes:  
- **dato** → el valor que guarda (ejemplo: un número)  
- **puntero (next)** → una referencia al siguiente nodo  

El primer nodo se llama **cabeza (head)** y el último apunta a **null**.  

Ejemplo:

head → [10] → [20] → [30] → null

---

## 2. ¿Por qué usar una lista ligada y no un array?
- En un **array**, los elementos están en posiciones fijas y seguidas en memoria.  
- En una **lista ligada**, los elementos pueden estar en cualquier lugar, conectados con punteros.  

**Ventajas de la lista ligada:**  
- Fácil **insertar o borrar** nodos sin mover todos los demás.  
- No hace falta saber el tamaño total desde el inicio.  

**Desventaja:**  
- Para acceder a un elemento, hay que recorrer la lista desde el inicio.  

---

## 3. Complejidad de operaciones
- **Insertar (insert):**  
  - Al inicio o al final → **O(1)**  
  - En posición intermedia → **O(n)**  

- **Eliminar (delete):**  
  - Primer nodo → **O(1)**  
  - Otro nodo → **O(n)**  

- **Buscar (search):**  
  - En el peor caso, recorrer toda la lista → **O(n)**  

---

## Conclusión
Una lista ligada es útil cuando necesitamos **muchas inserciones y eliminaciones**, pero no es tan rápida para acceder directamente a un elemento como un array.

