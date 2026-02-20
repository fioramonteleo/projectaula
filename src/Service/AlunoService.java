package Service;

import java.sql.Connection;
import java.sql.SQLException;

import Controller.AlunoDAO;
import Model.*;

public class AlunoService {
    private AlunoDAO alunoDAO;
    Aluno aluno;

    Connection connection;

    public AlunoService(AlunoDAO alunoDAO) {
    }


    public void cadastrarAluno(Aluno aluno) throws SQLException, ClassNotFoundException {
        //Verificar regras
        //Convert string para int
        String matriculaAluno = aluno.getMatricula();
        this.alunoDAO = new AlunoDAO();
        this.aluno = aluno;

        //Verifica se a matricula já é existente
        if (matriculaAluno != null && !matriculaAluno.trim().isEmpty()) {
            // Se o código chegar aqui, significa que o campo NÃO ESTÁ VAZIO (nem nulo, nem só espaços)
            // Agora você pode usar 'textoMatricula'
            System.out.println("Matrícula preenchida: " + matriculaAluno);
        } else {
            // Se chegar aqui, o campo está vazio, nulo ou só com espaços em branco.
            System.out.println("Erro: A matrícula não pode ser vazia.");
            // Exibir um JOptionPane para o usuário aqui ou lançar uma exceção de validação.
        }
        //Verifica se o campo nome está preenchido
        if (aluno.getNome() == null || aluno.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome do aluno invalido");
        }
        this.alunoDAO.adicionar(aluno);


    }
}
