package View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Vector;
import java.util.List;

import Controller.*;

public class PainelRelatorioAlunos extends JPanel {

    JTable table;
    JScrollPane scrollPane;
    JButton attList = new JButton("Atualizar");
    AlunoDAO alunoDAO;

    public PainelRelatorioAlunos(AlunoDAO alunoDAO) {
        this.alunoDAO = alunoDAO;
        setLayout(new BorderLayout());

        String[] colunas = {"Matricula", "Nome", "Email", "Telefone", "Data", "Presença"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        table = new JTable(model);

        scrollPane = new JScrollPane(table);
        this.add(scrollPane, BorderLayout.CENTER);

        carregarRelatorio();


    }

    private void carregarRelatorio() {
        try {
            // Obtenha a lista de dados combinados do Service
            List<Vector<Object>> dados = alunoDAO.listAlunoAula();

            // Limpe a tabela antes de carregar novos dados
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0); // Limpa todas as linhas

            // Adicione cada linha de dados à tabela
            for (Vector<Object> row : dados) {

                model.addRow(row);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao carregar o relatório de alunos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }

        add(attList, BorderLayout.SOUTH);

        attList.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                carregarRelatorio();
            }
        });
    }


}
