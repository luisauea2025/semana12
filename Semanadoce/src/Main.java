public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
        biblioteca.registrarUsuario(new Usuario("U2", "Luis"));

        biblioteca.añadirLibro(new Libro("ISBN-001", "Clean Code", "Robert C. Martin", "Software"));
        biblioteca.añadirLibro(new Libro("ISBN-002", "Effective Java", "Joshua Bloch", "Java"));

        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");

        System.out.println("Libros prestados por Ana:");
        for (Libro l : biblioteca.listarPrestados("U1")) {
            System.out.println(l);
        }

        biblioteca.devolverLibro("U1", "ISBN-001");

        System.out.println("Buscar por autor 'Bloch':");
        for (Libro l : biblioteca.buscarPorAutor("Bloch")) {
            System.out.println(l);
        }

        System.out.println("Buscar por categoría 'Software':");
        for (Libro l : biblioteca.buscarPorCategoria("Software")) {
            System.out.println(l);
        }
    }
}
