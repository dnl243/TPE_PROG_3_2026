# TPE Programación 3 - Primera Parte

## Objetivos

### Carga y procesamiento de datos

El primer objetivo consiste en implementar un algoritmo capaz de recibir los nombres de los archivos `.csv`, procesarlos y cargar toda la información necesaria en memoria para que luego pueda ser utilizada por los distintos servicios del sistema.

Durante la carga se construyen tanto las estructuras principales como las estructuras auxiliares necesarias para optimizar las búsquedas posteriores.

#### Estructuras principales

- `List<Camion> camiones`
- `List<Paquete> paquetes`

Estas estructuras almacenan todos los objetos cargados desde los archivos `.csv`.

#### Complejidad del constructor

```text
O(m + n)
```

Donde:

- `m` representa la cantidad de camiones.
- `n` representa la cantidad de paquetes.

La carga de estructuras auxiliares se realiza mediante recorridos lineales sobre la colección de paquetes.

---

## Servicio 1

### Descripción

Dado un código de paquete (`String`), retornar toda la información del paquete asociado.  
En caso de no existir, retornar `null`.

### Estructura utilizada

```java
HashMap<String, Paquete> paquetesPorCodigo
```

- La clave representa el código del paquete.
- El valor representa el objeto `Paquete`.

### Justificación

Se eligió `HashMap` porque permite realizar búsquedas directas por clave sin necesidad de recorrer toda la colección de paquetes.

### Complejidad

```text
O(1)
```

Complejidad promedio de acceso en una tabla hash.

---

## Servicio 2

### Descripción

Dado un booleano que indica si se buscan paquetes que contienen alimentos (`true`) o que no contienen alimentos (`false`), retornar el listado correspondiente.

### Estructuras utilizadas

```java
List<Paquete> paquetesConAlimentos
List<Paquete> paquetesSinAlimentos
```

### Justificación

Durante la carga inicial, los paquetes se separan en dos listas según si contienen alimentos o no.

De esta manera, el servicio evita realizar filtrados dinámicos sobre toda la colección de paquetes cada vez que se consulta.

### Complejidad

```text
O(1)
```

Ya que únicamente se retorna una de las dos listas previamente construidas.

---

## Servicio 3

### Descripción

Dados dos valores enteros que representan un nivel de urgencia mínimo y máximo, retornar todos los paquetes cuyo nivel de urgencia se encuentre dentro de ese rango (inclusive).

### Estructura utilizada

```java
List<List<Paquete>> paquetesPorUrgencia
```

Cada índice representa un nivel de urgencia y almacena la lista de paquetes correspondientes.

### Justificación

Debido a que los niveles de urgencia pertenecen a un dominio pequeño y acotado (0 - 100), se decidió utilizar acceso indexado mediante listas

Esto permite:

- acceso directo por urgencia en tiempo constante,
- evitar búsquedas logarítmicas,
- y simplificar la implementación del servicio.

Además, el costo de memoria adicional es mínimo, ya que únicamente se almacenan 101 listas.

### Complejidad

```text
O(r + k)
```

Donde:

- `r` representa la cantidad de niveles de urgencia recorridos.
- `k` representa la cantidad de paquetes retornados.

---

## Consideraciones generales

En esta primera parte del trabajo se priorizó:

- eficiencia de búsqueda,
- reducción de recorridos innecesarios,
- reutilización de estructuras auxiliares,
- optimización del tiempo de respuesta de los servicios,
- y simplicidad estructural.

Por este motivo, gran parte del procesamiento se realiza durante la carga inicial de datos, permitiendo luego resolver las consultas de manera eficiente.


---

# Segunda Parte - Asignación de paquetes a camiones

## Objetivo

La segunda parte del trabajo consiste en implementar algoritmos capaces de asignar paquetes a una flota de camiones respetando las restricciones de capacidad y características de cada vehículo.

El objetivo principal es encontrar una distribución válida de paquetes intentando maximizar la utilización de la flota y minimizar la cantidad de paquetes que quedan sin asignar.

Para resolver este problema se implementan dos estrategias diferentes:

* Algoritmo Greedy.
* Algoritmo Backtracking.

---

# Modelo del problema

Se cuenta con:

* Una lista de camiones disponibles.
* Una lista de paquetes que deben ser transportados.

Cada paquete posee información como:

* peso,
* nivel de urgencia,
* tipo de contenido (contiene alimentos o no),
* código identificador.

Cada camión posee:

* capacidad máxima de carga,
* capacidad restante,
* restricciones según su tipo.

Un paquete únicamente puede asignarse a un camión si cumple con las condiciones necesarias.

---

# Algoritmo Greedy

## Descripción

El algoritmo Greedy construye una solución de manera incremental tomando decisiones locales en cada paso.

Para cada paquete se recorren los camiones disponibles y se selecciona el primero que pueda transportarlo respetando las restricciones correspondientes.

La estrategia elegida prioriza asignar cada paquete intentando aprovechar la capacidad disponible de los camiones actuales.

---

## Estrategia utilizada

Para cada paquete:

1. Se analiza la lista de camiones.
2. Se descartan aquellos que no tengan capacidad suficiente y que no sean compatibles con el paquete.
3. Se asigna el paquete al primer camión válido encontrado.

---

## Justificación

Se eligió esta estrategia porque permite obtener una solución rápidamente sin explorar todas las combinaciones posibles.

Aunque no garantiza encontrar la solución óptima, reduce significativamente el tiempo de ejecución para grandes cantidades de paquetes.

---

## Complejidad

Sea:

* `n` cantidad de paquetes.
* `m` cantidad de camiones.

Se ordena la lista de paquetes:

```text
O(n log n)
```

Y para cada paquete se recorren todos los camiones:

```text
O(n * m)
```

Entonces:

```text
O(n log n + n * m)
```

---

# Algoritmo Backtracking

## Descripción

El algoritmo Backtracking busca encontrar una solución mediante exploración exhaustiva del espacio de posibilidades.

A diferencia del enfoque Greedy, no toma decisiones definitivas inmediatamente, sino que prueba distintas asignaciones y retrocede cuando una rama no puede producir una mejor solución.

---

## Estrategia utilizada

Para cada paquete:

1. Se intenta asignarlo en cada camión posible.
2. Se genera un nuevo estado de búsqueda.
3. Se continúa recursivamente con el siguiente paquete.
4. Si la asignación actual no mejora la solución encontrada, se deshace la elección y se prueba otra alternativa.

La solución almacenada mantiene:

* paquetes asignados,
* peso total sin asignar,
* cantidad de estados generados.

---

## Poda y optimización

Para reducir la cantidad de estados explorados se aplican podas sobre ramas que no pueden mejorar la solución actual.

De esta forma se evita continuar explorando configuraciones que ya son peores que la mejor solución encontrada.

---

## Complejidad

El espacio de soluciones crece según las combinaciones posibles entre paquetes y camiones.

En el peor caso:

```text
O(m^n)
```

Donde:

* `m` representa la cantidad de camiones.
* `n` representa la cantidad de paquetes.

Debido a su naturaleza exponencial, se utiliza principalmente para encontrar soluciones óptimas en instancias pequeñas o medianas.

---

# Comparación entre estrategias

| Algoritmo    | Ventaja                             | Desventaja                 | Complejidad        |
| ------------ | ----------------------------------- | -------------------------- | ------------------ |
| Greedy       | Rápido y simple de implementar      | No asegura solución óptima | O(n log n + n * m) |
| Backtracking | Encuentra la mejor solución posible | Alto costo computacional   | O(m^n)             |

---

# Consideraciones finales

En la segunda parte se priorizó el análisis de algoritmos de resolución de problemas combinatorios.

El enfoque Greedy permite obtener soluciones eficientes en poco tiempo, mientras que Backtracking permite explorar alternativas y obtener mejores resultados mediante búsqueda exhaustiva.

## La combinación de ambas estrategias permite comparar el costo computacional frente a la calidad de las soluciones obtenidas.
