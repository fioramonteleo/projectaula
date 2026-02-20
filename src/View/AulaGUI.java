package View;

import javax.swing.*;
import javax.swing.text.MaskFormatter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import Controller.*;
import Model.*;

public class AulaGUI extends JPanel {


    //Model.Aulas aulas;
    AulaDAO aulaDAO;

    JButton cadAula = new JButton("Confirmar frequência");


    public AulaGUI(AulaDAO aulaDAO) throws SQLException, ClassNotFoundException, ParseException {
        this.aulaDAO = aulaDAO;

        setSize(1000, 1000);
        setLayout(null);

        JTextField tfId = new JTextField();
        tfId.setBounds(60, 10, 50, 20);
        tfId.setColumns(3);
        JLabel lblId = new JLabel("Id aula:");
        lblId.setBounds(0, 10, 200, 20);
        add(tfId);
        add(lblId);

        JTextField tfMatriculaA = new JTextField();
        tfMatriculaA.setBounds(60, 60, 200, 20);
        JLabel lblMatriculaA = new JLabel("Matricula:");
        lblMatriculaA.setBounds(0, 60, 200, 20);
        add(tfMatriculaA);
        add(lblMatriculaA);

        JLabel lblData = new JLabel("Data:");
        lblData.setBounds(0, 110, 200, 20);
        add(lblData);
        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        MaskFormatter maskData = new MaskFormatter("##/##/####");
        JFormattedTextField tfData = new JFormattedTextField(maskData);
        tfData.setBounds(60, 110, 200, 20);
        //tfData.setColumns(10);
        add(tfData);

        JLabel lblPresenca = new JLabel("Presença:");
        lblPresenca.setBounds(0, 160, 200, 20);
        add(lblPresenca);

        String[] opcoesPresenca = {"Presente", "Falta"};
        JComboBox<String> cbPresenca = new JComboBox<>(opcoesPresenca);
        cbPresenca.setBounds(60, 160, 80, 20);
        add(cbPresenca);

        cadAula.setBounds(65, 250, 180, 20);
        add(cadAula);

        JLabel lblDescricao = new JLabel("Descricao:");
        lblDescricao.setBounds(450, 170, 200, 20);
        add(lblDescricao);

       /* JTextField tfDescricao = new JTextField();
        tfDescricao.setBounds(500, 170, 200, 100);
        add(tfDescricao);
        
        */

        cadAula.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int idStr = Integer.parseInt(tfId.getText());
                String presenca = (String) cbPresenca.getSelectedItem();
                String dataStr = tfData.getText().replace("_", "");
                String matricula = tfMatriculaA.getText();
                Integer id;
                LocalDate data;

                try {
                    //converte o id
                    id = Integer.parseInt(tfId.getText());

                    //Converte a data usando o formato declarado
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    data = LocalDate.parse(dataStr, formatter);

                    //Se funcionou cria o objeto aulas

                    Aulas aulas = new Aulas(id, data, presenca, matricula);

                    aulaDAO.addAula(aulas);
                    tfData.setText("");
                    tfId.setText("");
                    tfMatriculaA.setText("");
                    cbPresenca.setSelectedIndex(0);
                } catch (NumberFormatException ex) { // se id for invalido
                    JOptionPane.showMessageDialog(null, "Formato de id invalido");
                    ex.printStackTrace();
                } catch (java.time.format.DateTimeParseException ex) {
                    JOptionPane.showMessageDialog(null, "Formato de data invalido");
                    ex.printStackTrace();
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(null, "Erro de validação dos dados");
                } catch (SQLException | ClassNotFoundException ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao acessar o banco de dados");
                    ex.printStackTrace();
                }


            }
        });


    }
}
