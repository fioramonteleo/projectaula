package View;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.text.ParseException;

import Controller.*;
import Service.AlunoService;

public class MainFrame extends JFrame {
    private JdbcConnection jdbcConnection;
    private JTabbedPane tabbedPane;

    private AlunoDAO alunoDAO;

    private AlunoService alunoServiceService;
    AulaDAO aulaDAO;

    public MainFrame() throws SQLException, ClassNotFoundException, ParseException {
        super("Gerenciamento de Alunos e Model.Aulas particulares");
        jdbcConnection = new JdbcConnection();

        try {
            alunoDAO = new AlunoDAO();
            alunoServiceService = new AlunoService(alunoDAO);
            aulaDAO = new AulaDAO(jdbcConnection);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        tabbedPane = new JTabbedPane();

        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        PainelRelatorioAlunos relatorioAlunos = new PainelRelatorioAlunos(alunoDAO);
        PainelLista painelLista = new PainelLista(alunoDAO);
        AlunoGUI alunoGUI = new AlunoGUI();
        AulaGUI aulaGUI = new AulaGUI(aulaDAO);
        tabbedPane.addTab("Relatorio", relatorioAlunos);
        tabbedPane.addTab("Lista de Alunos", painelLista);
        tabbedPane.addTab("Aluno", alunoGUI);
        tabbedPane.addTab("Aula", aulaGUI);
        add(tabbedPane, BorderLayout.CENTER);


        setVisible(true);


    }


}
