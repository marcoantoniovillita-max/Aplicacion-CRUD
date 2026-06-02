package com.example.crudlibro.controladores;

import com.example.crudlibro.modelos.Libro;
import java.util.ArrayList;

public interface ILibroBD {
    void agregar(Libro libro);
    void actualizar(int id, Libro libro);
    void borrar(int id);
    ArrayList<Libro> listarTodos();
}