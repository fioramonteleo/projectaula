import Controller.JdbcConnection;
import View.MainFrame;

import java.sql.*;
import java.text.ParseException;
import java.lang.*;
import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



    public static void main(String[] args) throws Exception {

        JdbcConnection jdbcConnection = new JdbcConnection();
        Connection connection = jdbcConnection.getConnection();

        SwingUtilities.invokeLater(() -> {
            try {
                new MainFrame();
            } catch (SQLException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(null,
                        "Erro ao iniciar a aplicação: " + e.getMessage(),
                        "Erro de Inicialização",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace(); // Imprime o stack trace no console para depuração
                System.exit(1); // Encerra a aplicação
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        });;





    }



 }




