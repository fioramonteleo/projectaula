package View;

import Controller.AlunoDAO;
import Model.Aluno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import Controller.*;

public class PainelLista extends JPanel {

    JButton attList = new JButton("Atualizar");

    private JTable table;
    private AlunoDAO cadastroAluno;

    public PainelLista(AlunoDAO cadastroAluno) throws SQLException, ClassNotFoundException {
        this.cadastroAluno = cadastroAluno;

        setLayout(new BorderLayout());

        //Definir as colunas da tabela
        String[] colunas = {"Matricula", "nome", "idade", "email", "telefone"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);//0 para 0 linhas

        table = new JTable(model);

        //Criar um painel de rollagem
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        //Chama os dados para a tablea
        cadastroAluno.lista();
        carregarDados();

    }


    public void carregarDados() throws SQLException, ClassNotFoundException {
        try {
            List<Aluno> alunos = cadastroAluno.lista();

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);

            for (Aluno aluno : alunos) {
                Vector<Object> row = new Vector<Object>();
                row.add(aluno.getMatricula());
                row.add(aluno.getNome());
                row.add(aluno.getIdade());
                row.add(aluno.getEmail());
                row.add(aluno.getTel());
                //row.add(aluno.getSituacao())
                model.addRow(row);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Erro ao carregar os dados");
        }

        add(attList, BorderLayout.SOUTH);

        attList.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    carregarDados();
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }


}
