package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Tarefas;
import model.TarefaPrioritaria;
import model.Prioridade;

public class TarefaDAO {

	public void salvar(Tarefas tarefa) {
        String sql = "INSERT INTO tarefas (titulo, descricao, concluida, prioridade) VALUES (?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.isConcluido());
            
            if (tarefa instanceof TarefaPrioritaria) {
                TarefaPrioritaria tp = (TarefaPrioritaria) tarefa;
                stmt.setString(4, tp.getPrioridade().name());
            } else {
                stmt.setString(4, "NENHUMA");
            }
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	public List<Tarefas> listarTodos() {
        String sql = "SELECT * FROM tarefas";
        List<Tarefas> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String titulo = rs.getString("titulo");
                String descricao = rs.getString("descricao");
                String prioStr = rs.getString("prioridade");
                boolean concluida = rs.getBoolean("concluida");
                int idBanco = rs.getInt("id"); 
                
                Tarefas tarefa;
                if (prioStr != null && !prioStr.equals("NENHUMA")) {
                    tarefa = new TarefaPrioritaria(titulo, descricao, Prioridade.valueOf(prioStr));
                } else {
                    tarefa = new Tarefas(titulo, descricao);
                }
                
                tarefa.setConcluido(concluida);
                
                tarefa.setId(idBanco);
                
                lista.add(tarefa);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void concluir(String titulo) {
        String sql = "UPDATE tarefas SET concluida = true WHERE titulo = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, titulo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletar(String titulo) {
        String sql = "DELETE FROM tarefas WHERE titulo = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, titulo);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}