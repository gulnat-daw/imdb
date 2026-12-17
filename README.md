# imdb_dwes

Proyecto del módulo **Desarrollo Web en Entorno Servidor** (2.º DAW). Versión reducida de IMDb con Spring Boot, JPA y MariaDB.

**Autora:** Gulnat Pettit

**Entrega actual:** `entrega-ut2`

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
2. Ejecuta `imdb_dwes_entidades.sql` en phpMyAdmin. Crea una base de datos nueva con
    nombre imdb_dwes e Import el fichero `imdb_dwes_entidades.sql`. 
3. Hay que cambiar en application.properties el apartado de spring.jpa.show-sql=false
    y de spring.jpa.properties.hibernate.format_sql=false, y he puesto el usuario (root), sin contraseña, //localhost:3306/imdb_dwes.
4. Para arrancar abra  /org.tpn81954.imdb/ImdbApplication y executalo con un triangulo verde.
     Debe ver en la consola los resultados de 10 comprobaciones.

## Qué hace

Este proyecto conecta una aplicación Spring Boot con la base de datos `imdb_dwes` (MariaDB, en mi ordenador) usando JPA.

En esta entrega he hecho el mapeo del modelo de clases a la base de datos:
- Cada tabla tiene su entidad (`Actor`, `Comment`, `Director`, `Genre`, `Movie`, `MovieList`, `Role`, `RoleId` y `User`).
- Las relaciones entre ellas (uno a muchos y muchos a muchos) están mapeadas con las anotaciones de JPA.
- Los tipos de Java coinciden con las columnas de la base de datos.

Para probar que el mapeo funciona hay una clase de consola (`ComprobacionConsola`) que ejecuta 10 comprobaciones seguidas al arrancar:
- De la 1 a la 8 consultan datos: la ficha de una película, su reparto, la filmografía de un actor, películas por director o por género, las mejor
  valoradas, las que no tienen nota y las que contienen una palabra en el título.
- La 9 crea un usuario, un comentario y una lista de prueba.
- La 10 crea una película de prueba con todo lo que la rodea y después la
  borra, para ver qué se borra solo y qué hay que borrar a mano.

Los datos se cargan en dos pasos: primero ejecuto a mano el script `imdb_dwes_entidades.sql` (actores, directores, géneros y películas) y después
Spring ejecuta `imdb_dwes_relaciones.sql` al arrancar.

### Entrega 1 · UT2

- Hay 9 entidades: `Actor`, `Comment`, `Director`, `Genre`, `Movie`, `MovieList`, `Role`, `RoleId` y `User`.
- Hay 2 enumerated: `Gender` y `UserRole`.
- Según el diagrama de clases, se ha mapeado siguiente relaciones:
    `Movie-Genre`: bidireccional @ManyToMany, `Movie` is propietario de la tabla `movies_genres`, `Genre` usa mappedBy.
    `Movie-Director`: bidireccional @ManyToMany, `Movie` is propietario de la tabla `movies_directors`, `Director` usa mappedBy.
    `MovieList- Movie`: unidireccional @ManyToMany, porque diagram tiene una flecha. 
    `Actor-Role, Movie-Role`: bidireccional @OneToMany / @ManyToOne. `Role` tiene clave forranea.
    `User-Comment, Movie-Comment, User-MovieList`: bidireccional @OneToMany /@ManyToOne
- La clase `ComprobacionConsola` está en el paquete `org.tpn81954.imdb.app`. Se ejecuta sola cada vez que arranco la aplicación, porque lleva `@Component` e implementa `CommandLineRunner`. No tiene menú. Lanza las diez comprobaciones una detrás de otra y escribe un título antes de
cada una, por ejemplo `== 3 · Filmografía de Kevin Bacon ==`. Así puedo comparar lo que sale con el resultado esperado.
- Las consultas las hacen los repositorios, con métodos cuyo nombre indica lo que buscan. Solo uso una `@Query`, para contar las películas de una lista. No filtro listas en Java, solo ordeno los nombres para mostrarlos.

- Comprobaciones 1 a 8: solo leen datos. Muestran una película con sus géneros y directores, su reparto, las películas de un actor, de un director y de un género, las diez
  mejores, las que no tienen nota y las que tienen «the» en el título.
- Comprobación 9: crea el usuario `prueba`, un comentario suyo y su lista «Ciencia ficción», pero solo si no existen. Antes de crear cada cosa la busco. Por eso, si arranco
  otra vez la aplicación, no se crea nada repetido. Después leo los datos de la base de datos para comprobar que están.
- Comprobación 10: crea una película de prueba con un director, un género, un papel de Kevin Bacon y un comentario, y la añade a la lista. Muestra los números, borra la película
  y los vuelve a mostrar. Lo hago en dos transacciones: una para crear todo y otra para borrar. Así las entidades están gestionadas y puedo usar las colecciones que Hibernate carga más tarde (las perezosas).
  Los números los consulto fuera de las transacciones, para que salgan de la base de datos.

## Cómo se prueba

La clase `ComprobacionConsola` se ejecuta sola cada vez que arranco la aplicación, porque lleva `@Component` e implementa `CommandLineRunner`. Lanza las diez comprobaciones una detrás de otra y escribe un título antes de
cada una, por ejemplo `== 3 · Filmografía de Kevin Bacon ==`. Así puedo comparar lo que sale con el resultado esperado.
Si algo no se encuentra, el programa lanza un error con un mensaje claro. Ese error se captura para que las demás comprobaciones sigan funcionando.

## Qué filas deben tener las tablas intermedias

Una tabla intermedia tiene una fila por cada enlace entre dos entidades. No guarda datos propios, solo las dos claves. Una pareja de claves no puede repetirse, y ninguna de las dos
puede ser nula.

| Tabla                | Qué filas debe tener                                                                                                                                                | Columnas                       |
|----------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------|
| `movies_genres`      | Una fila por cada género de cada película. La película 207992 tiene 3 (Action, Sci-Fi, Thriller). Hay 6 filas con el género Sci-Fi, una por película.               | `movie_id`, `genre_id`         |
| `movies_directors`   | Una fila por cada director de cada película. La película 207992 tiene 2 (Andy y Larry Wachowski). Quentin Tarantino tiene 4.                                        | `movie_id`, `director_id`      |
| `movie_lists_movies` | Una fila por cada película de cada lista. La lista «Ciencia ficción» tiene 6 filas (7 mientras existe la película de prueba).                                       | `list_id`, `movie_id`          |
| `roles`              | Una fila por cada actor en cada película, con el nombre del personaje. La película 207992 tiene 36. Kevin Bacon tiene 9 (10 mientras existe la película de prueba). | `actor_id`, `movie_id`, `role` |

`roles` no es solo una tabla intermedia, porque además guarda el nombre del personaje, y por eso tiene su propia entidad (`Role`). Su clave primaria son las dos claves juntas, clave compuesta.

- El resultado de una ejecución completa está guardado en `salida-consola.txt`.

## Decisiones y limitaciones

- `Role` con una clave compuesta: el diagrama muestra un identificador de tipo entero (Integer), pero la base de datos proporcionada tiene una clave primaria (actor_id, movie_id), por lo que has utilizado @EmbeddedId y @MapsId.
- Lombok y la recursividad: `@ToString.Exclude` en las colecciones inversas para evitar bucles infinitos.
- Enums: @Enumerated(EnumType.STRING) por `Gender` and `UserRole`.
- Para ejecutar: la conección al base de datos imdb_dwes en phpMyAdmin, application.properties con ajustes del usuario (root), sin contraseña, puerto 3306.
  He puesto los ajustes de spring.jpa.show-sql=false y de spring.jpa.properties.hibernate.format_sql=false. La clase main es ImdbApplication que ejecuta el proyecto.

### 1. Lado propietario en cada relación muchos a muchos

- Movie – Genre: el propietario es `Movie` (tiene `@JoinTable` `movies_genres`). `Genre`usa `mappedBy = "genres"`.
- Movie – Director: el propietario es `Movie` (tiene `@JoinTable` de los directores).`Director` usa `mappedBy = "directors"`.
- MovieList – Movie: el propietario es `MovieList` (tiene `@JoinTable` `movie_lists_movies`). `Movie` no tiene nada.

Elegí `Movie` porque es la clase central: cuando se crea una película se le dicen sus géneros y sus directores, y los géneros y directores ya existen antes. En
`MovieList` no había otra opción: la relación solo la conoce `MovieList` (la flecha del diagrama sale de ella), así que tiene que ser la propietaria.

### 2. Por qué Role es una clase

Porque guarda un dato propio, el nombre del personaje (`characterName`). Un `@ManyToMany`con `@JoinTable` solo guarda las dos claves y no puede guardar columnas extra. Además la tabla
`roles` de la base de datos tiene tres columnas (`actor_id`, `movie_id` y `role`) y su clave primaria es la pareja `actor_id` + `movie_id`. Por eso `Role` es una entidad con dos
`@ManyToOne` (a `Actor` y a `Movie`) y una clave compuesta (`@EmbeddedId` y `@MapsId`). `Actor` y `Movie` tienen un `@OneToMany` hacia `Role`.

### 3. Por qué MovieList conoce sus películas pero Movie no sabe sus listas

Porque en el diagrama: la relación `contiene` tiene una flecha hacia `Movie`, es decir, es unidireccional. Una lista tiene que saber qué películas contiene, pero una película
no necesita saber en qué listas está.
`Movie` ya tiene muchas relaciones y no quiero cargarla más. Si quería saber en qué listas está una película, se puede hacer con una consulta
desde `MovieListRepository`, sin cambiar el mapeo.

### 4. Cascadas
Usé cascada en `Movie.comments` porque un comentario no tiene sentido sin su película.
cascade = CascadeType.ALL: al guardar, actualizar o eliminar una película, se aplica lo mismo a sus comentarios.
Sin la cascada en `Movie.comments`, la consola tendría que borrar los comentarios a mano (`commentRepository.deleteByMovieId`) antes de `movieRepository.delete`. Si no
lo hiciera, el `DELETE` de la película fallaría por la clave ajena `comments.movie_id`, porque quedarían filas de `comments` apuntando a una película que ya no existe.

### 5. Cómo evité LazyInitializationException
- Comprobación 1: el repositorio usa `@EntityGraph`, que carga los géneros y los directores en la misma consulta que la película.
- Comprobaciones 2 y 3: las consultas de `RoleRepository` también usan `@EntityGraph`para cargar el actor y la película de cada papel.
- Comprobación 10: el alta y el borrado se hacen dentro de una transacción (`TransactionTemplate`), así la sesión sigue abierta mientras uso las colecciones.
- Comprobaciones 9 y 10, recuentos: no recorro colecciones. Cuento con consultas del repositorio (`countMovies`).
- El método `run` no es transaccional a propósito, para que las lecturas vayan de verdad a la base de datos.

### 6. Por qué Integer y Long

Los `id` de `Movie`, `Director`, `Actor` y `Genre` son `Integer` porque el diagrama lo dice y las columnas de la base de datos son `int`. Los números de los datos que tenemos (como
    207992) caben de sobra. Las claves de `Role` también son `Integer` para que coincidan con las de `Actor` y `Movie`, a las que apuntan.
Los `id` de `User`, `Comment` y `MovieList` son `Long` porque el diagrama lo dice y son datos que crea la propia aplicación y que pueden crecer sin límite (usuarios, comentarios y listas).
Un `Long` aguanta muchísimos más registros que un `Integer`. No da problema mezclarlos: en `movie_lists_movies`, `list_id` es `Long` y `movie_id` es `Integer`.

### Limitaciones

- Un actor solo puede tener un papel en cada película, porque la clave primaria de la tabla `roles` es la pareja `actor_id` + `movie_id`. Si un actor hace dos personajes en la misma
  película, la base de datos no lo permite.
- Busco actores y directores por nombre y apellido. Si hubiera dos personas con el mismo nombre completo, la búsqueda daría error.
- La contraseña del usuario `prueba` se guarda en texto plano, porque en esta entrega no hay inicio de sesión ni cifrado.
- El usuario (root) y la contraseña (sin contraseña) de la base de datos están escritos en `application.properties`.
- La consola se ejecuta cada vez que arranca la aplicación y los datos de la comprobación 9 (usuario, comentario y lista) se quedan en la base de datos. Si se borran, se vuelven a
  crear en el siguiente arranque.
- No hay pruebas automáticas. La consola hace de batería de pruebas.

## Uso de IA

La he usado para entender las relaciones en `Role` y enumerated, @ToString.Exclude, @EntityGraph,cómo funciona una transacción, escribir el código de `ComprobaciónConsola`.

### Entrega 2 · UT3-4

- Hay 8 entidades: `Actor`, `Comment`, `Director`, `Genre`, `Movie`, `MovieList`, `Role` y `User`.
- Hay 2 enumerated: `Gender` y `UserRole`.
- La clase de consola deja de ejecutarse. Quíté @Component. La consola ya no se evalúa: desde ahora se comprueba en el navegador.
- Usé e importé  imdb_dwes_pruebas.sql porque base de datos no tiene usuarios, comentarios ni listas, y la ficha de una película o la página de una lista no se
  pueden comprobar vacías.
- La lógica de cada página está en un servicio, igual que en la Entrega 1.

