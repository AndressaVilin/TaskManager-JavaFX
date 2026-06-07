package util;

import java.util.ArrayList;
import java.util.List;

public class ListaGenerica<T> {
    private List<T> elementos = new ArrayList<>();

    public void adicionar(T elemento) {
        elementos.add(elemento);
    }

    public List<T> listarTodos() {
        return elementos;
    }

    public void remover(T elemento) {
        elementos.remove(elemento);
    }

    public List<T> getElementos() {
        return elementos;
    }
}