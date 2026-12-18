package org.tpn81954.imdb.app;

import org.tpn81954.imdb.entity.*;
import org.tpn81954.imdb.entity.UserRole;
import org.tpn81954.imdb.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

//@Component // en la entrega 2 se quita
@RequiredArgsConstructor // genera el constructor con los atributos "final"
public class ComprobacionConsola implements CommandLineRunner {

    private static final int MATRIX = 207992;
    private static final String USUARIO = "prueba";
    private static final String LISTA = "Ciencia ficción";

    private final ActorRepository actorRepository;
    private final DirectorRepository directorRepository;
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;
    private final MovieListRepository movieListRepository;
    private final TransactionTemplate transaccion;

    @Override
    public void run(String[] args) {
        ejecutar(this::comprobacion1);
        ejecutar(this::comprobacion2);
        ejecutar(this::comprobacion3);
        ejecutar(this::comprobacion4);
        ejecutar(this::comprobacion5);
        ejecutar(this::comprobacion6);
        ejecutar(this::comprobacion7);
        ejecutar(this::comprobacion8);
        ejecutar(this::comprobacion9);
        ejecutar(this::comprobacion10);
    }

    // Una comprobación que falla no impide que se ejecuten las demás
    private void ejecutar(Runnable comprobacion) {
        try {
            comprobacion.run();
        } catch (IllegalArgumentException e) {
            // Aquí llegarán los mensajes de las excepciones que lancemos nosotros
            System.out.println(e.getMessage());
        }
    }

    // ---------- Comprobaciones ----------
    private void comprobacion1() {
        titulo(1, "Ficha de la película " + MATRIX);
        // El EntityGraph del repositorio carga géneros y directores junto con la película
        Optional<Movie> encontrada = movieRepository.findWithGenresAndDirectorsById(MATRIX);
        if (encontrada.isEmpty()) {
            throw new IllegalArgumentException("No existe la película " + MATRIX);
        }
        Movie pelicula = encontrada.get();
        System.out.println(pelicula.getName() + ", " + pelicula.getYear() + ", " + pelicula.getRating());
        // sorted() solo ordena para mostrar (un HashSet no tiene orden)
        System.out.println("Géneros: " + pelicula.getGenres().stream()
                .map(Genre::getName).sorted().collect(Collectors.joining(", ")));
        System.out.println("Directores: " + pelicula.getDirectors().stream()
                .map(d -> d.getFirstName() + " " + d.getLastName()).sorted().collect(Collectors.joining(", ")));
    }

    private void comprobacion2() {
        titulo(2, "Reparto de la película " + MATRIX);
        List<Role> reparto = roleRepository.findByMovieIdOrderByActorLastNameAscActorFirstNameAsc(MATRIX);
        for (Role papel : reparto) {
            System.out.println(papel.getActor().getFirstName() + " " + papel.getActor().getLastName()
                    + " (" + papel.getCharacterName() + ")");
        }
        System.out.println("Total: " + reparto.size() + " papeles");
    }

    private void comprobacion3() {
        titulo(3, "Filmografía de Kevin Bacon");
        List<Role> papeles = roleRepository.findByActorFirstNameAndActorLastNameOrderByMovieYear("Kevin", "Bacon");
        for (Role papel : papeles) {
            System.out.println(papel.getMovie().getName() + " (" + papel.getMovie().getYear()
                    + ", " + papel.getCharacterName() + ")");
        }
        System.out.println("Total: " + papeles.size() + " películas");
    }

    private void comprobacion4() {
        titulo(4, "Películas de Quentin Tarantino");
        mostrarPeliculas(movieRepository.findByDirectorsFirstNameAndDirectorsLastNameOrderByYear("Quentin", "Tarantino"));
    }

    private void comprobacion5() {
        titulo(5, "Películas del género Sci-Fi, de mayor a menor nota");
        mostrarPeliculas(movieRepository.findByGenresNameOrderByRatingDesc("Sci-Fi"));
    }

    private void comprobacion6() {
        titulo(6, "Las 10 películas con mejor nota");
        mostrarPeliculas(movieRepository.findTop10ByRatingIsNotNullOrderByRatingDescNameAsc());
    }

    private void comprobacion7() {
        titulo(7, "Películas sin nota");
        mostrarPeliculas(movieRepository.findByRatingIsNullOrderByName());
    }

    private void comprobacion8() {
        titulo(8, "Películas cuyo título contiene «the»");
        mostrarPeliculas(movieRepository.findByNameContainingIgnoreCaseOrderByName("the"));
    }

    private void comprobacion9() {
        titulo(9, "Datos de prueba: usuario, comentario y lista");

        // "Si no existe": antes de crear cada cosa, la buscamos
        User usuario;
        Optional<User> existente = userRepository.findByUsername(USUARIO);
        if (existente.isEmpty()) {
            User nuevo = new User();
            nuevo.setUsername(USUARIO);
            nuevo.setEmail("prueba@imdb.com");
            nuevo.setPassword("prueba");
            nuevo.setUserRole(UserRole.USER);
            nuevo.setActive(true);
            nuevo.setCreatedAt(LocalDateTime.now());
            usuario = userRepository.save(nuevo);
            System.out.println("Creado el usuario " + USUARIO);
        } else {
            usuario = existente.get();
        }

        if (!commentRepository.existsByAuthorIdAndMovieId(usuario.getId(), MATRIX)) {
            Comment comentario = new Comment();
            comentario.setText("Comentario de prueba");
            comentario.setAuthor(usuario);
            comentario.setMovie(buscarPelicula(MATRIX));
            comentario.setCreatedAt(LocalDateTime.now());
            comentario.setUpdatedAt(LocalDateTime.now());
            commentRepository.save(comentario);
            System.out.println("Creado el comentario");
        }

        if (movieListRepository.findByOwnerIdAndName(usuario.getId(), LISTA).isEmpty()) {
            MovieList lista = new MovieList();
            lista.setName(LISTA);
            lista.setDescription("Películas de ciencia ficción");
            lista.setCreatedAt(LocalDateTime.now());
            lista.setOwner(usuario);
            // las mismas películas de la comprobación 5
            lista.getMovies().addAll(movieRepository.findByGenresNameOrderByRatingDesc("Sci-Fi"));
            movieListRepository.save(lista);
            System.out.println("Creada la lista «" + LISTA + "»");
        }

        // Leer de nuevo de la base de datos
        MovieList lista = buscarLista(usuario.getId(), LISTA);
        System.out.println("La lista «" + LISTA + "» tiene " + movieListRepository.countMovies(lista.getId()) + " películas");
        System.out.println("La película " + MATRIX + " tiene " + commentRepository.countByMovieId(MATRIX) + " comentario(s)");
    }

    private void comprobacion10() {
        titulo(10, "Crear y borrar una película de prueba");

        User usuario = buscarUsuario(USUARIO);
        Long listaId = buscarLista(usuario.getId(), LISTA).getId();

        // Alta en una transacción: las entidades están gestionadas y las colecciones perezosas se pueden usar
        Integer pruebaId = transaccion.execute(estado -> {
            Director director = buscarDirector("Quentin", "Tarantino");
            Genre genero = buscarGenero("Sci-Fi");
            Actor bacon = buscarActor("Kevin", "Bacon");
            MovieList lista = movieListRepository.findById(listaId).get();

            Movie prueba = new Movie();
            prueba.setName("Película de prueba");
            prueba.setYear(2024);
            prueba.setRating(7.0f);
            prueba.getDirectors().add(director);  // Movie es el lado propietario: esto guarda las filas
            prueba.getGenres().add(genero);
            movieRepository.save(prueba);         // primero la película...

            Role papel = new Role();              // ...y después lo que apunta a ella
            papel.setCharacterName("Personaje de prueba");
            papel.setActor(bacon);
            papel.setMovie(prueba);
            roleRepository.save(papel);

            Comment comentario = new Comment();
            comentario.setText("Comentario sobre la película de prueba");
            comentario.setAuthor(usuario);
            comentario.setMovie(prueba);
            comentario.setCreatedAt(LocalDateTime.now());
            comentario.setUpdatedAt(LocalDateTime.now());
            commentRepository.save(comentario);

            lista.getMovies().add(prueba);        // MovieList es la propietaria de movie_lists_movies
            return prueba.getId();
        });

        System.out.println("Antes del borrado:");
        mostrarEstado(pruebaId, listaId);

        transaccion.executeWithoutResult(estado -> {
            Movie prueba = buscarPelicula(pruebaId);
            MovieList lista = movieListRepository.findById(listaId).get();

            lista.getMovies().remove(prueba);              // movie_lists_movies: la limpiamos nosotros
            roleRepository.deleteByMovieId(pruebaId);      // roles.movie_id: la limpiamos nosotros
            movieRepository.delete(prueba);                // movies_genres y movies_directors: las limpia Hibernate
                                                            // comments: los borra la cascada de Movie.comments
        });

        System.out.println("Después del borrado:");
        mostrarEstado(pruebaId, listaId);
    }

    // ---------- Búsquedas: Optional vacío -> excepción con mensaje ----------
    private Movie buscarPelicula(int id) {
        Optional<Movie> pelicula = movieRepository.findById(id);
        if (pelicula.isEmpty()) {
            throw new IllegalArgumentException("No existe la película " + id);
        }
        return pelicula.get();
    }

    private Actor buscarActor(String nombre, String apellido) {
        Optional<Actor> actor = actorRepository.findByFirstNameAndLastName(nombre, apellido);
        if (actor.isEmpty()) {
            throw new IllegalArgumentException("No existe el actor " + nombre + " " + apellido);
        }
        return actor.get();
    }

    private Director buscarDirector(String nombre, String apellido) {
        Optional<Director> director = directorRepository.findByFirstNameAndLastName(nombre, apellido);
        if (director.isEmpty()) {
            throw new IllegalArgumentException("No existe el director " + nombre + " " + apellido);
        }
        return director.get();
    }

    private Genre buscarGenero(String nombre) {
        Optional<Genre> genero = genreRepository.findByName(nombre);
        if (genero.isEmpty()) {
            throw new IllegalArgumentException("No existe el género " + nombre);
        }
        return genero.get();
    }

    private User buscarUsuario(String username) {
        Optional<User> usuario = userRepository.findByUsername(username);
        if (usuario.isEmpty()) {
            throw new IllegalArgumentException("No existe el usuario " + username);
        }
        return usuario.get();
    }

    private MovieList buscarLista(Long usuarioId, String nombre) {
        Optional<MovieList> lista = movieListRepository.findByOwnerIdAndName(usuarioId, nombre);
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("No existe la lista " + nombre);
        }
        return lista.get();
    }

    // ---------- Utilidades ----------
    private void titulo(int numero, String texto) {
        System.out.println();
        System.out.println("== " + numero + " · " + texto + " ==");
    }

    private void mostrarPeliculas(List<Movie> peliculas) {
        for (Movie pelicula : peliculas) {
            System.out.println(pelicula.getName() + " (" + pelicula.getYear() + ")"
                    + (pelicula.getRating() != null ? ", nota " + pelicula.getRating() : ""));
        }
        System.out.println("Total: " + peliculas.size());
    }

    private void mostrarEstado(Integer pruebaId, Long listaId) {
        System.out.println("  Películas de Kevin Bacon: "
                + roleRepository.countByActorFirstNameAndActorLastName("Kevin", "Bacon"));
        System.out.println("  Películas de la lista: " + movieListRepository.countMovies(listaId));
        System.out.println("  Existe la película de prueba: " + movieRepository.existsById(pruebaId));
        System.out.println("  Papeles de la película de prueba: " + roleRepository.countByMovieId(pruebaId));
        System.out.println("  Comentarios de la película de prueba: " + commentRepository.countByMovieId(pruebaId));
    }
}