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
O(m + n log n)
```

Donde:

- `m` representa la cantidad de camiones.
- `n` representa la cantidad de paquetes.

La complejidad está dominada por la construcción del `TreeMap` utilizado en el servicio 3.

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
TreeMap<Integer, List<Paquete>> paquetesPorUrgencia
```

- La clave representa el nivel de urgencia.
- El valor representa la lista de paquetes asociados a esa urgencia.

### Justificación

Se eligió `TreeMap` porque mantiene las claves ordenadas automáticamente, permitiendo utilizar:

```java
subMap(urgenciaMinima, true, urgenciaMaxima, true)
```

para acceder únicamente a las urgencias comprendidas dentro del rango solicitado.

Esto evita recorrer todos los paquetes del sistema en cada consulta.

### Complejidad

```text
O(log n + k)
```

Donde:

- `n` representa la cantidad de niveles de urgencia almacenados en el `TreeMap`.
- `k` representa la cantidad de paquetes retornados.

El término `log n` corresponde a la búsqueda del rango dentro del árbol balanceado, mientras que `k` corresponde a la construcción de la lista resultado.

---

## Consideraciones generales

En esta primera parte del trabajo se priorizó:

- eficiencia de búsqueda,
- reducción de recorridos innecesarios,
- reutilización de estructuras auxiliares,
- y optimización del tiempo de respuesta de los servicios.

Por este motivo, gran parte del procesamiento se realiza durante la carga inicial de datos, permitiendo luego resolver las consultas de manera eficiente.