import java.util.*;

public class Biblioteca {
    private Map<String, Libro> catalogoPorIsbn;
    private Map<String, Usuario> usuariosPorId;
    private Set<String> isbnsPrestados;

    public Biblioteca() {
        catalogoPorIsbn = new HashMap<>();
        usuariosPorId = new HashMap<>();
        isbnsPrestados = new HashSet<>();
    }

    public void añadirLibro(Libro libro) {
        catalogoPorIsbn.put(libro.getIsbn(), libro);
    }

    public void quitarLibro(String isbn) {
        if (!isbnsPrestados.contains(isbn)) {
            catalogoPorIsbn.remove(isbn);
        } else {
            System.out.println("No se puede quitar, el libro está prestado.");
        }
    }

    public void registrarUsuario(Usuario u) {
        usuariosPorId.put(u.getId(), u);
    }

    public void darBajaUsuario(String id) {
        Usuario u = usuariosPorId.get(id);
        if (u != null && u.getIsbnsPrestados().isEmpty()) {
            usuariosPorId.remove(id);
        } else {
            System.out.println("No se puede dar de baja, tiene libros prestados.");
        }
    }

    public void prestarLibro(String idUsuario, String isbn) {
        Usuario u = usuariosPorId.get(idUsuario);
        Libro l = catalogoPorIsbn.get(isbn);

        if (u == null || l == null) {
            System.out.println("Usuario o libro no encontrado.");
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("El libro ya está prestado.");
            return;
        }

        u.getIsbnsPrestados().add(isbn);
        isbnsPrestados.add(isbn);
        System.out.println("Libro prestado: " + l.getTitulo() + " a " + u.getNombre());
    }

    public void devolverLibro(String idUsuario, String isbn) {
        Usuario u = usuariosPorId.get(idUsuario);
        if (u != null && u.getIsbnsPrestados().remove(isbn)) {
            isbnsPrestados.remove(isbn);
            System.out.println("Libro devuelto: " + isbn);
        } else {
            System.out.println("El usuario no tenía este libro.");
        }
    }

    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> result = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Libro> buscarPorAutor(String texto) {
        List<Libro> result = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getAutor().toLowerCase().contains(texto.toLowerCase())) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Libro> buscarPorCategoria(String texto) {
        List<Libro> result = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getCategoria().toLowerCase().contains(texto.toLowerCase())) {
                result.add(l);
            }
        }
        return result;
    }

    public List<Libro> listarPrestados(String idUsuario) {
        List<Libro> result = new ArrayList<>();
        Usuario u = usuariosPorId.get(idUsuario);
        if (u != null) {
            for (String isbn : u.getIsbnsPrestados()) {
                result.add(catalogoPorIsbn.get(isbn));
            }
        }
        return result;
    }
}
