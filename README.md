# imdb_dwes

<!--
  PLANTILLA DEL README · Proyecto imdb_dwes
  Copia este fichero en la raíz de tu proyecto con el nombre README.md
  y sustituye cada comentario como este por tu texto. Los comentarios
  (lo que va entre <!- - y - ->) no se ven en la vista previa: bórralos
  cuando completes cada apartado.

  Elementos de Markdown que vas a necesitar (todos aparecen en esta plantilla):
    # Título          ## Apartado          ### Subapartado
    - elemento de una lista            1. paso numerado
    **negrita**        *cursiva*         `código en línea`
    Un bloque de código va entre dos líneas con tres acentos graves (```).

  Para ver cómo queda, abre el fichero en IntelliJ y pulsa el botón de
  vista previa (arriba a la derecha del editor).
-->

Proyecto del módulo **Desarrollo Web en Entorno Servidor** (2.º DAW). Versión reducida de IMDb con Spring Boot, JPA y MariaDB.

**Autor o autora:** <!-- Gulnat Pettit -->

**Entrega actual:** `entrega-ut2` <!-- Cámbiala en cada entrega -->

## Modelo de clases

Este es el modelo de clases del enunciado general. IntelliJ y GitHub lo dibujan a partir de este bloque.

```mermaid
classDiagram
  direction LR
  class Movie {
    Integer id
    String name
    Integer year
    Float rating
    String posterUrl
  }
  class Director {
    Integer id
    String firstName
    String lastName
  }
  class Genre {
    Integer id
    String name
  }
  class Actor {
    Integer id
    String firstName
    String lastName
    Gender gender
  }
  class Role {
    Integer id
    String characterName
  }
  class Gender {
    <<enumeration>>
    M
    F
  }
  class User {
    Long id
    String username
    String email
    String password
    UserRole userRole
    boolean active
    LocalDateTime createdAt
  }
  class UserRole {
    <<enumeration>>
    USER
    ADMIN
  }
  class Comment {
    Long id
    String text
    LocalDateTime createdAt
    LocalDateTime updatedAt
  }
  class MovieList {
    Long id
    String name
    String description
    LocalDateTime createdAt
  }
  Movie "1..*" -- "1..*" Director : dirigida por
  Movie "*" -- "1..*" Genre : clasificada en
  Actor "1" -- "*" Role : interpreta
  Movie "1" -- "*" Role : reparto
  Actor ..> Gender
  User ..> UserRole
  User "1" -- "*" Comment : escribe
  Movie "1" -- "*" Comment : recibe
  User "1" -- "*" MovieList : crea
  MovieList "*" --> "*" Movie : contiene
```

## Cómo arrancar

<!--
  Los pasos para que otra persona ponga en marcha tu proyecto sin preguntarte.
  Usa una lista numerada. Por ejemplo:
-->

1. Requisitos: Java 21, MariaDB e IntelliJ IDEA.
2. Ejecuta `imdb_dwes_entidades.sql` en HeidiSQL. <!-- Explica cómo -->
3. <!-- Qué hay que cambiar en application.properties -->
4. <!-- Cómo se arranca y qué se ve en la consola cuando todo va bien -->

## Qué hace

<!--
  Qué hace tu proyecto en esta entrega. En cada entrega añades lo nuevo
  debajo de lo anterior, con un subapartado por entrega. Por ejemplo:
-->

### Entrega 1 · UT2

- <!-- Qué entidades y relaciones has mapeado -->
- <!-- Qué hace la clase de consola -->

## Cómo se prueba

<!--
  Cómo se comprueba que funciona. En la entrega 1: cómo se ejecutan las
  comprobaciones de la consola, qué filas deben tener las tablas
  intermedias y dónde está salida-consola.txt.
-->

## Decisiones y limitaciones

<!--
  Tus decisiones de diseño y lo que no funciona o has dejado sin hacer.
  En la entrega 1, responde aquí a las seis preguntas del enunciado,
  cada una en su subapartado. Entre tres y seis líneas por pregunta,
  con referencias a tu código, por ejemplo `Movie.directors`.
-->

### 1. Lado propietario de cada relación muchos a muchos

<!-- Tu respuesta -->

### Limitaciones

- <!-- Lo que no funciona o no has terminado. Si no hay nada, escríbelo. -->

## Uso de IA

<!--
  Indica que no has usado inteligencia artificial o, si la profesora lo
  ha permitido en algún momento, para qué la has usado.
-->
