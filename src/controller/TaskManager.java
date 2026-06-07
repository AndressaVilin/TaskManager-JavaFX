package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Tarefas;
import model.TarefaPrioritaria;
import model.Prioridade;
import dao.TarefaDAO;

public class TaskManager {

    @FXML private TextField txtTitulo;
    @FXML private TextField txtDescricao;
    @FXML private ComboBox<String> comboPrioridade;
    
    @FXML private TableView<Tarefas> tabelaTarefas;
    @FXML private TableColumn<Tarefas, Integer> colId;
    @FXML private TableColumn<Tarefas, String> colTitulo;
    @FXML private TableColumn<Tarefas, String> colDescricao;
    @FXML private TableColumn<Tarefas, String> colPrioridade;
    @FXML private TableColumn<Tarefas, String> colStatus;

    private TarefaDAO tarefaDAO = new TarefaDAO();
    private ObservableList<Tarefas> dadosTabela = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));
        
        colPrioridade.setCellValueFactory(cellData -> {
            if (cellData.getValue() instanceof TarefaPrioritaria) {
                return new javafx.beans.property.SimpleStringProperty(((TarefaPrioritaria) cellData.getValue()).getPrioridade().name());
            }
            return new javafx.beans.property.SimpleStringProperty("NENHUMA");
        });

        colStatus.setCellValueFactory(cellData -> 
            new javafx.beans.property.SimpleStringProperty(cellData.getValue().isConcluido() ? "Concluída" : "Pendente")
        );

        atualizarTabela();
    }

    @FXML
    public void salvarTarefa() {
        String titulo = txtTitulo.getText();
        String descricao = txtDescricao.getText();
        String prioridadeSelecionada = comboPrioridade.getValue();

        if (titulo.isEmpty() || descricao.isEmpty()) return;

        Tarefas novaTarefa;
        if (prioridadeSelecionada != null && !prioridadeSelecionada.equals("NENHUMA")) {
            novaTarefa = new TarefaPrioritaria(titulo, descricao, Prioridade.valueOf(prioridadeSelecionada));
        } else {
            novaTarefa = new Tarefas(titulo, descricao);
        }

        tarefaDAO.salvar(novaTarefa);
        
        txtTitulo.clear();
        txtDescricao.clear();
        comboPrioridade.setValue("NENHUMA");
        
        atualizarTabela();
    }

    @FXML
    public void concluirTarefa() {
        Tarefas selecionada = tabelaTarefas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            tarefaDAO.concluir(selecionada.getTitulo());
            atualizarTabela();
        }
    }

    @FXML
    public void removerTarefa() {
        Tarefas selecionada = tabelaTarefas.getSelectionModel().getSelectedItem();
        if (selecionada != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Deseja mesmo excluir esta tarefa?", ButtonType.YES, ButtonType.NO);
            alert.showAndWait();
            
            if (alert.getResult() == ButtonType.YES) {
                tarefaDAO.deletar(selecionada.getTitulo());
                atualizarTabela();
            }
        }
    }

    private void atualizarTabela() {
        dadosTabela.clear();
        dadosTabela.addAll(tarefaDAO.listarTodos());
        tabelaTarefas.setItems(dadosTabela);
    }
}