package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    
    private static final String URL = "jdbc:mysql://localhost:3306/taskmanager_db"; 
    private static final String USUARIO = "root"; 
    private static final String SENHA = "qwe123"; 

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
           
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver do MySQL não foi encontrado! Verifique o Passo 2.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados! Verifique se o MySQL está ligado ou se a senha está certa.");
            e.printStackTrace();
            return null;
        }
    }
}