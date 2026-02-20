import Controller.JdbcConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Screen extends JFrame {
    private UsuarioDao usuarioDao;
    public class UsuarioDao {
        private Connection connection; // Você precisaria inicializar esta conexão

        public UsuarioDao(Connection connection) {
            this.connection = connection;
        }


        public void CadastraUser(String nome, String idadeString) throws SQLException {
            int idadeInt = Integer.parseInt(idadeString);
            String sql = "insert into alunos (nome,idade) values(?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, idadeString);
            ps.execute();
            JOptionPane.showMessageDialog(Screen.this,"Cadastro realizado!",
                    "Cadastro",JOptionPane.INFORMATION_MESSAGE);
        }


    }
    JdbcConnection jdbcConnection = new JdbcConnection();
    Connection connection;

    public Screen() throws SQLException, ClassNotFoundException {
        this.connection = jdbcConnection.getConnection();

        this.usuarioDao = new UsuarioDao(this.connection);
        JButton botaoCad = new JButton("Cadastrar Usuario");

        setVisible(true);
        setSize(800, 500);
        setTitle("Aula JCheck Box");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);
        JTextField nome = new JTextField("teste n");

        nome.setBounds(150, 150, 100, 60);
        nome.setFont(new Font("Arial", Font.PLAIN, 20));
        add(nome);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        JTextField idade = new JTextField("teste");
        idade.setBounds(100, 200, 200, 30);
        idade.setFont(new Font("Arial", Font.PLAIN, 20));
        add(idade);
        JTextField email = new JTextField();
        JTextField telefone = new JTextField();
        add(botaoCad);
        botaoCad.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nomeUser = nome.getText();
                String idadeUser = idade.getText();

                if (nomeUser.isEmpty() || idadeUser.isEmpty()) {
                    JOptionPane.showMessageDialog(Screen.this,
                            "Por favor, preencha os dados",
                            "Erro de validação",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                try {
                    usuarioDao.CadastraUser(nomeUser, idadeUser);
                    JOptionPane.showMessageDialog(Screen.this,
                            "Cadastro realizado!",
                            "Cadastro",
                            JOptionPane.INFORMATION_MESSAGE);
                }catch (SQLException ex) { // <-- VOCÊ PRECISA DESTE BLOCO 'CATCH' EXATAMENTE AQUI!
                    JOptionPane.showMessageDialog(Screen.this,
                            "Erro no banco de dados: " + ex.getMessage(),
                            "Erro de DB",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace(); // Para depuração no console
                } catch (NumberFormatException ex) { // <-- E ESTE TAMBÉM, se você converter idade de String para int no DAO
                    // (o que é o ideal se for int no banco)
                    JOptionPane.showMessageDialog(Screen.this,
                            "A idade deve ser um número válido.",
                            "Erro de Formato",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace(); // Para depuração no console
                } catch (IllegalArgumentException ex) { // <-- Se o seu DAO lançar esta exceção (por exemplo, na idade inválida)
                    JOptionPane.showMessageDialog(Screen.this,
                            "Erro nos dados: " + ex.getMessage(),
                            "Erro de Validação",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }

            }





        });


    }



}

