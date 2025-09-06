package com.uea.tarea9;

import java.util.*;

public class Biblioteca {
    private final Map<String, Libro> catalogoPorIsbn;
    private final Map<String, Usuario> usuariosPorId;
    private final Set<String> isbnsPrestados;

    public Biblioteca() {
        catalogoPorIsbn = new HashMap<>();
        usuariosPorId = new HashMap<>();
        isbnsPrestados = new HashSet<>();
    }

    // --- Funcionalidades ---
    public void añadirLibro(Libro libro) {
        catalogoPorIsbn.put(libro.getIsbn(), libro);
    }

    public void quitarLibro(String isbn) {
        if (!isbnsPrestados.contains(isbn)) { // no quitar si está prestado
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

        if (u == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        if (l == null) {
            System.out.println("Libro no encontrado.");
            return;
        }
        if (isbnsPrestados.contains(isbn)) {
            System.out.println("Libro ya prestado.");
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
            System.out.println("Libro devuelto: " + isbn + " por " + u.getNombre());
        } else {
            System.out.println("El usuario no tiene prestado este libro.");
        }
    }

    public List<Libro> buscarPorTitulo(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Libro> buscarPorAutor(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getAutor().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Libro> buscarPorCategoria(String texto) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : catalogoPorIsbn.values()) {
            if (l.getCategoria().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    public List<Libro> listarPrestados(String idUsuario) {
        List<Libro> resultado = new ArrayList<>();
        Usuario u = usuariosPorId.get(idUsuario);
        if (u != null) {
            for (String isbn : u.getIsbnsPrestados()) {
                resultado.add(catalogoPorIsbn.get(isbn));
            }
        }
        return resultado;
    }
}
