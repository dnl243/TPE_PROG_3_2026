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
