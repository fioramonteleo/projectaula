package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.ParseException;
import javax.swing.JFormattedTextField;
import javax.swing.text.MaskFormatter;

import Controller.*;
import Model.*;
import Service.AlunoService;


public class AlunoGUI extends JPanel {
    JdbcConnection jdbcConnection = new JdbcConnection();
    Connection connection;

    AlunoService alunoService;
    AulaDAO aulaDAO = new AulaDAO(jdbcConnection);
    AlunoDAO alunoDAO = new AlunoDAO();
    JTextField tfMatricula = new JTextField();
    JTextField tfNome = new JTextField();
    JTextField tfIdade = new JTextField();
    JTextField tfEmail = new JTextField();
    MaskFormatter telMask = new MaskFormatter("(##) #####-####");
    JFormattedTextField tfTel = new JFormattedTextField(telMask);
    JLabel lblMatricula = new JLabel("Matricula");
    JLabel lblNome = new JLabel("Nome");
    JLabel lblIdade = new JLabel("Idade");
    JLabel lblEmail = new JLabel("Email");
    JLabel lblTel = new JLabel("Tel");
    JButton btnCad = new JButton("Cadastrar");
    JButton btnEx = new JButton("Excluir");
    JButton btnAtt = new JButton("Atualizar");


    public AlunoGUI() throws SQLException, ClassNotFoundException, ParseException {
        this.alunoService = new AlunoService(alunoDAO);
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.lightGray);
        painel.setBorder(BorderFactory.createTitledBorder("Cadastro de alunos"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        JPanel painel2 = new JPanel(new GridBagLayout());
        painel2.setBackground(Color.lightGray);
        painel2.setBorder(BorderFactory.createTitledBorder("Excluir alunos"));
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 5, 5, 5);


        setLayout(new BorderLayout());
        tfMatricula.setBounds(65, 30, 200, 20);
        lblMatricula.setText("Matricula:");
        lblMatricula.setBounds(0, 30, 200, 20);
        add(tfMatricula);
        add(lblMatricula);
        tfNome.setBounds(65, 80, 200, 20);
        lblNome.setText("Nome:");
        lblNome.setBounds(0, 80, 200, 20);
        add(tfNome);
        add(lblNome);
        tfIdade.setBounds(65, 130, 200, 20);
        lblIdade.setText("Idade:");
        lblIdade.setBounds(0, 130, 200, 20);
        add(tfIdade);
        add(lblIdade);
        tfEmail.setBounds(65, 180, 200, 20);
        lblEmail.setText("Email:");
        lblEmail.setBounds(0, 180, 200, 20);
        add(tfEmail);
        add(lblEmail);
        tfTel.setBounds(65, 230, 200, 20);
        lblTel.setText("Tel:");
        lblTel.setBounds(0, 230, 200, 20);
        add(tfTel);
        add(lblTel);

        JTextField exAluno = new JTextField();
        exAluno.setBounds(750, 30, 200, 20);
        add(exAluno);
        JLabel matExAluno = new JLabel("Matricula:");
        matExAluno.setBounds(685, 30, 200, 20);
        add(matExAluno);

        btnAtt.setBounds(200, 280, 100, 20);
        add(btnAtt);
        btnAtt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = tfNome.getText();
                String idadeStr = tfIdade.getText();
                String email = tfEmail.getText();
                String tel = tfTel.getText();
                String matricula = tfMatricula.getText();

                Integer idadeNumerica = Integer.parseInt(idadeStr);


                Aluno aluno = new Aluno(nome, idadeNumerica, email, tel, matricula);
                try {
                    alunoDAO.attCad(aluno);
                    tfNome.setText("");
                    tfIdade.setText("");
                    tfEmail.setText("");
                    tfTel.setText("");
                    tfMatricula.setText("");
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }


            }
        });


        btnCad.setBounds(65, 280, 100, 20);
        add(btnCad);
        btnCad.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = tfNome.getText();
                String idadeStr = tfIdade.getText();
                String email = tfEmail.getText();
                String tel = tfTel.getText();
                String matricula = tfMatricula.getText();

                Integer idadeNumerica = Integer.parseInt(idadeStr);


                Aluno aluno = new Aluno(nome, idadeNumerica, email, tel, matricula);
                try {
                    alunoService.cadastrarAluno(aluno);
                    tfNome.setText("");
                    tfIdade.setText("");
                    tfEmail.setText("");
                    tfTel.setText("");
                    tfMatricula.setText("");
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }


            }
        });

        btnEx.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String matriculaParaExcluir = exAluno.getText().trim();
                if (matriculaParaExcluir.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Digite a matrícula do aluno a ser excluído.", "Erro de Validação", JOptionPane.WARNING_MESSAGE);
                    return; // Para a execução se o campo estiver vazio
                }
                int confirm = JOptionPane.showConfirmDialog(null,
                        "Tem certeza que deseja excluir o aluno com matrícula: " + matriculaParaExcluir + "?",
                        "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        aulaDAO.delAula(matriculaParaExcluir);
                        alunoDAO.excluir(matriculaParaExcluir);
                        JOptionPane.showMessageDialog(null, "Aluno excluido com sucesso!");
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(null, "Falha ao excluir", ex.getMessage(), JOptionPane.WARNING_MESSAGE);
                    } catch (ClassNotFoundException ex) {
                        JOptionPane.showMessageDialog(null, "Erro de JDBC", ex.getMessage(), JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
        add(btnEx);
        btnEx.setBounds(685, 80, 100, 20);


        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painel, painel2);
        //splitPane.setResizeWeight(0.5); // Divide 50/50 inicialmente
        splitPane.setDividerLocation(650); // Largura fixa para painel da esquerda
        painel.setMinimumSize(new Dimension(400, 0));  // largura mínima
        painel.setMaximumSize(new Dimension(400, Integer.MAX_VALUE));  // impede expansão
        splitPane.setContinuousLayout(true);
        splitPane.setEnabled(false);
        add(splitPane);


    }
}
