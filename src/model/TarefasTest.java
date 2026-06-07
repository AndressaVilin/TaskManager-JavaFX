package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import exceptions.TituloInvalidoException;
import exceptions.DescricaoInvalidaException;

public class TarefasTest {

    private Tarefas tarefaTeste;

    @BeforeEach
    public void setUp() {
        tarefaTeste = new Tarefas("Estudar Java", "Fazer os testes com JUnit");
    }

    @AfterEach
    public void tearDown() {
        tarefaTeste = null;
    }

    @Test
    public void testCriacaoTarefaComSucesso() {
        assertNotNull(tarefaTeste);
        assertEquals("Estudar Java", tarefaTeste.getTitulo());
        assertEquals("Fazer os testes com JUnit", tarefaTeste.getDescricao());
        assertFalse(tarefaTeste.isConcluido()); 
    }

    @Test
    public void testCriacaoTarefaComTituloVazio() {
        assertThrows(TituloInvalidoException.class, () -> {
            tarefaTeste.setTitulo("");
        });
    }

    @Test
    public void testCriacaoTarefaComDescricaoVazia() {
        assertThrows(DescricaoInvalidaException.class, () -> {
            tarefaTeste.setDescricao("");
        });
    }

    @Test
    public void testModificarStatusParaConcluido() {
        tarefaTeste.setConcluido(true);
        assertTrue(tarefaTeste.isConcluido());
    }
}