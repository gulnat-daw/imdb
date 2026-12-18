# imdb_dwes

Proyecto del módulo **Desarrollo Web en Entorno Servidor** (2.º DAW). Versión reducida de IMDb con Spring Boot, JPA y MariaDB.

**Autora:** Gulnat Pettit

**Entrega actual:** `entrega-ut3`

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

1. Requisitos: Java 21, MariaDB e IntelliJ IDEA.
2. Desde Entrega 1: Se usa lo mismo proyecto de Intelij, sino con modelo diferente.  
3. No hay cambios en application.properties: el apartado de spring.jpa.show-sql=false
    y de spring.jpa.properties.hibernate.format_sql=false, el usuario (root), sin contraseña, //localhost:3306/imdb_dwes.
4. La clase de consola deja de ejecutarse. Quíté @Component. La consola ya no se evalúa: desde ahora se comprueba en el navegador.
5. Usé e importé  imdb_dwes_pruebas.sql porque base de datos no tiene usuarios, comentarios ni listas, y la ficha de una película o la página de una lista no se
  pueden comprobar vacías.
6. Para arrancar comprueba que MariaDB está en marcha, abra  /org.tpn81954.imdb/ImdbApplication y executalo con un triangulo verde. 
7. Espera a ver Tomcat started on port 8080 y Started ImdbApplication. Debe poner http: /localhost:8080/ en el browser para obtener las vistas.

## Qué hace
- Hay 8 entidades: `Actor`, `Comment`, `Director`, `Genre`, `Movie`, `MovieList`, `Role` y `User`.
- Hay 2 enumerated: `Gender` y `UserRole`.
- La lógica de cada página está en un servicio, igual que en la Entrega 1.
  Este proyecto convierte el modelo de datos de IMDB (películas, actores, directores, géneros, comentarios y listas), que ya estaba mapeado con JPA sobre MariaDB, en una aplicación web consultable desde el navegador.
  Para ello usa Spring Boot con Thymeleaf y sigue una arquitectura por capas: repositorios, servicios, controladores y plantillas.

### Entrega 2 · UT3
Las reglas de cada página se resuelven en las capas inferiores y no en la vista. Los repositorios aplican el filtrado y la ordenación con métodos derivados o consultas JPQL, sin filtrar listas en Java.
Por ejemplo, el ranking excluye las películas sin nota y desempata por título, la filmografía se ordena por año y los comentarios van del más reciente al más antiguo.
Los servicios, con @Transactional(readOnly = true), construyen DTOs ya preparados: el autor de un comentario aparece como «Usuario dado de baja» cuando corresponde, y una película sin nota muestra «Sin nota». 
Así las plantillas solo muestran datos y nunca reciben entidades, lo que evita LazyInitializationException y no expone datos como la contraseña del usuario.

Las vistas construidas son:

Portada (CU-01): las 10 mejores películas, con cartel, título, año y nota, enlazadas a su ficha.
Ficha de película (CU-03): datos, géneros, directores enlazados, reparto enlazado con su papel y comentarios, con la marca «editado».
Fichas de actor y de director (CU-04 y CU-05): sus películas enlazadas y ordenadas por año.
Lista por su id (CU-12): nombre, descripción, dueño y sus películas.

Páginas que funcionan, con su ruta y lo que muestran. La comprobación se hace en el navegador, con la aplicación arrancada en `http://localhost:8080`.

| Ruta                       | Qué muestra                                                                                                                                                                                                                                      |
|----------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `/`                        | Portada (CU-01): las 10 mejores películas con cartel, título, año y nota, enlazadas a su ficha. Excluye las películas sin nota y desempata por título.                                                                                           |
| `/movies/{id}`             | Ficha de película (CU-03): año, nota o «Sin nota», géneros, directores enlazados, reparto enlazado con su papel (ordenado por apellido) y comentarios del más reciente al más antiguo, con la marca «editado» y el autor «Usuario dado de baja». |
| `/actors/{id}`             | Ficha de actor (CU-04): sus películas enlazadas, con el año y el papel, ordenadas por año. Ejemplo: `/actors/22591` (Kevin Bacon, 9 películas).                                                                                                  |
| `/directors/{id}`          | Ficha de director (CU-05): sus películas enlazadas y ordenadas por año. Ejemplo: `/directors/78273` (Quentin Tarantino, 4 películas).                                                                                                            |
| `/lists/{id}`              | Lista por su id (CU-12): nombre, descripción, dueño y sus películas por título. Ejemplo: `/lists/1` («Ciencia ficción», de `ana`, 6 películas).                                                                                                  |
| `/movies/buscar?texto=...` | Búsqueda de películas por nombre, ordenadas por título.                                                                                                                                                                                          |
| `/actors/buscar?texto=...` | Búsqueda de actores por nombre.                                                                                                                                                                                                                  |

Si el id no existe, la aplicación responde con la página de error 404, no con un error 500. Todas las páginas comparten los fragmentos `cabeza`, `cabecera` y `pie`, y el menú enlaza con las vistas.

## Cómo se prueba

| Ruta               | Qué muestra                                                                                                                                                                               |
|--------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `/`                | Portada (CU-01):10 películas, de Godfather, The (9.0) a Garden State (8.3).Reservoir Dogs (8.3) queda fuera por el desempate, y las dos sin nota no aparecen. Cada una enlaza a su ficha. |
| `/movies/207992`   | Ficha de película (CU-03): Matrix, The, 1999, 8.5; Action, Sci-Fi y Thriller; Andy y Larry Wachowski, enlazados; 36 papeles, entre ellos Keanu Reeves. Tres comentarios.                  |
| `/actors/22591`    | Ficha de actor (CU-04):   Kevin Bacon, 9 películas.                                                                                                                                       |
| `/directors/78273` | Ficha de director (CU-05): Quentin Tarantino, 4 películas.                                                                                                                                |
| `/lists/1`         | Lista por su id (CU-12): «Ciencia ficción», de `ana`, 6 películas.                                                                                                                        |
| `/movies/9999`     | Con F12 › Red: 404, 404, 404, 404 y 400, cada uno con su página de error, con la cabecera y el pie de la aplicación.                                                                      |
| `/actors/9999`     |                                                                                                                                                                                           |

## Decisiones y limitaciones

- Capas separadas: Los repositorios resuelven el filtrado y la ordenación (métodos derivados y una consulta JPQL), los servicios construyen DTOs y los controladores solo ponen datos en el modelo. Las plantillas nunca reciben entidades.
- Reglas en la consulta: El ranking excluye las películas sin nota (`RatingIsNotNull`) y desempata por título. La filmografía parte de `Role` y se ordena por el año de la película. Los comentarios van del más reciente al más antiguo.
- `Role` con `id` propio: Se quitó la clave compuesta (`@EmbeddedId` y `@MapsId`) y la clase `RoleId`. La restricción única es `(actor_id, movie_id, role)`, de modo que un actor puede tener dos papeles distintos en la misma película, pero no repetir el mismo.
- Nota opcional: `Movie.rating` es `Float`, no `float`, porque algunas películas no tienen nota. La ficha muestra «Sin nota» y la portada y el ranking no las incluyen.
- Autor resuelto en el servicio: El DTO del comentario lleva el nombre de usuario o «Usuario dado de baja», y un indicador `editado` cuando `updatedAt` no es nulo.
- Un solo `detail.html` por entidad: con los fragmentos `cabeza`, `cabecera` y `pie` compartidos.
- Consola retirada:La clase de consola ya no tiene `@Component` (o se ha borrado), porque la comprobación se hace ahora en el navegador.

### 1. Sigue la petición GET /movies/9999 desde el navegador hasta la página que se ve: qué clase y qué método intervienen en cada paso, y quién decide que el código sea 404.
Cuando el servidor Tomcat recibe  la petición, DispatcherServlet es como el cartero, mira la dirección y busca a quién se la da.
Se la da a MovieController, al método que tiene @GetMapping("/{id}"). El controlador le pide la película a MovieServiceImpl.findById.
El servicio le pregunta al repositorio: «¿Tienes la película 9999?». El repositorio dice: «No». El servicio lanza NoEncontradoException.
Esa excepción decide el 404. Tiene escrito @ResponseStatus(HttpStatus.NOT_FOUND), que quiere decir «esto no existe». Spring busca la página error/404.html y la enseña.

### 2. ¿Por qué tus controladores reciben DTO y no entidades? ¿Qué pasaría en la ficha de una película si el controlador pusiera en el Model la entidad Movie , con open-in-view=false ?
Un DTO es una cajita con solo lo que la página necesita. La entidad es la película entera, con todas las cosas. 
Con open-in-view=false, la conexión con la base de datos se cierra cuando el servicio termina. Si pusiera la entidad Movie en el Model, la página intentaría leer los géneros después.
Pero ya no hay conexión y se rompe con LazyInitializationException. Con DTO, el servicio lo lee todo antes de cerrar, y la página ya no necesita la base de datos.

### 3. ¿Dónde se leen el reparto y los comentarios de una película, y por qué ahí no da LazyInitializationException ?
Se leen en MovieServiceImpl.findById. Ese método tiene @Transactional(readOnly = true), que es como una puerta que sigue abierta. Mientras la puerta está abierta,
puedo leer el actor y el autor. Luego los copio a RoleResumen y CommentResumen. Al controlador solo le llegan esas cajitas, y por eso no da LazyInitializationException.

### 4. . ¿Por qué cada servicio tiene una interfaz y una implementación, y por qué se le pasan los repositorios por el constructor?
Interfaz: el controlador solo sabe qué hace el servicio, no cómo. Así se puede cambiar el servicio sin tocar el controlador.
Constructor: así el servicio es con todo lo que necesita. Los campos son final, y no se pueden cambiar después.

### 5. El comentario 1 de Matrix contiene <b> . ¿Cómo se ve en tu página y por qué? ¿Qué cambiaría con th:utext y qué riesgo tendría si el comentario lo hubiera escrito cualquier usuario?
En página se ve el texto tal cual, con <b> escrito y sin negrita. Pasa porque th:text convierte < en un símbolo seguro (&lt;), y el navegador lo trata como letras normales.
Con th:utext, Thymeleaf no lo convierte. El navegador vería <b> como una orden y pondría negrita. El peligro: si un usuario malo escribe un comentario con <script>,
el navegador de todos lo ejecutaría. Eso se llama XSS. Por eso no se usa th:utext con lo que escribe la gente.

### 6. ¿Qué fragmentos tienes y cuál recibe parámetros? Si mañana hay que añadir un enlace Mis listas al menú de todas las páginas, ¿qué ficheros cambias?
Hay 3 fragmentos, todos en fragmentos.html:
- cabeza(titulo): este es el único que recibe un parámetro, el título de la página.
- cabecera: la barra de arriba con el menú.
- pie: lo de abajo.
Para añadir «Mis listas» cambio solo un fichero: fragmentos.html. Pon una línea en cabecera: <a th:href="@{/lists}">Mis listas</a>. Todas las páginas usan esa misma cabecera, así que el cambio llega a todas.

## Uso de IA
Solo para aclarar algunos conceptos de teoría. Principalmente usé Practica3.1 y Practica4.1.




