package Controller;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import Model.Aluno;

public class AlunoDAO {

    JdbcConnection jdbcConnection = new JdbcConnection();
    Connection connection;


    public void adicionar(Aluno aluno) throws SQLException, ClassNotFoundException {
        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("insert into alunos (nome, idade, email, telefone, matricula) values (?,?,?,?,?)")) {

            ps.setString(1, aluno.getNome());
            ps.setInt(2, aluno.getIdade());
            ps.setString(3, aluno.getEmail());
            ps.setString(4, aluno.getTel());
            ps.setString(5, aluno.getMatricula());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Aluno cadastrado com sucesso");

        }


    }

    public List<Aluno> lista() throws SQLException, ClassNotFoundException {
        List<Aluno> alunos = new ArrayList<Aluno>();
        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("select * from alunos");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) { // Loop que lê cada linha do resultado
                // Mapeia os dados da linha do ResultSet para um objeto Model.Aluno
                String matricula = rs.getString("matricula");
                String nome = rs.getString("nome");
                int idade = rs.getInt("idade");
                String email = rs.getString("email");
                String tel = rs.getString("telefone");

                // Crie um objeto Model.Aluno com os dados
                Aluno aluno = new Aluno(nome, idade, email, tel, matricula);
                alunos.add(aluno); // Adiciona o objeto à lista
            }
            return alunos;

        }
    }

    public void excluir(String matricula) throws SQLException, ClassNotFoundException {
        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("delete from alunos where matricula = ?")) {
            ps.setString(1, matricula);
            ps.executeUpdate();
        }

    }

    public void attCad(Aluno aluno) throws SQLException, ClassNotFoundException {
        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("update alunos set nome = ?, idade = ?,email = ?, telefone = ? " +
                     "where matricula = ?")) {
            ps.setString(1, aluno.getNome());
            ps.setInt(2, aluno.getIdade());
            ps.setString(3, aluno.getEmail());
            ps.setString(4, aluno.getTel());
            ps.setString(5, aluno.getMatricula());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Model.Aluno atualizado com sucesso");
        }
    }

    public List<Vector<Object>> listAlunoAula() throws SQLException, ClassNotFoundException {
        List<Vector<Object>> dados = new ArrayList<>();
        String sql = "SELECT l.matricula, l.nome, l.idade, l.email, l.telefone, a.data, a.presenca " +
                "FROM alunos l LEFT JOIN aula a ON l.matricula = a.matricula";

        try (Connection con = jdbcConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getString("l.matricula"));
                row.add(rs.getString("l.nome"));
                row.add(rs.getString("l.email"));
                row.add(rs.getString("l.telefone"));
                row.add(rs.getString("a.data"));
                row.add(rs.getString("a.presenca"));
                String dataAula = rs.getString("a.data");
                String presencaAula = rs.getString("a.presenca");
                if (dataAula != null) {
                    row.add(dataAula);
                    row.add(presencaAula);
                } else {
                    row.add("N/A");
                    row.add("N/A");
                }
                dados.add(row);
            }


        }
        return dados;
    }


}
