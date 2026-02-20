package Controller;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;

import Model.*;

public class AulaDAO {

    public AulaDAO(JdbcConnection jdbcConnection) {
        this.jdbcConnection = jdbcConnection;
    }

    Aulas aulas;


    JdbcConnection jdbcConnection = new JdbcConnection();
    Connection connection;

    public void addAula(Aulas aulas) throws SQLException, ClassNotFoundException {
        String sql = "insert into aula (id, data, presenca,matricula) values (?, ?, ?, ?)";
        connection = jdbcConnection.getConnection();
        this.aulas = aulas;

        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, aulas.getId());
            ps.setString(2, aulas.getData().format(DateTimeFormatter.ISO_LOCAL_DATE));
            ps.setString(3, aulas.getPresenca());
            ps.setString(4, aulas.getMatricula());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Aula adicionada com sucesso!");


        }
    }

    public void delAula(String matricula) throws SQLException, ClassNotFoundException {
        String delete = "delete from aula where matricula = ?";
        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(delete)) {
            ps.setString(1, matricula);
            ps.executeUpdate();

        }

    }

}
