package Model;

public class Aluno {

    String matricula;
    String nome;
    Integer idade;
    String email;
    String tel;
    //String situacao;


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Aluno(String nome, Integer idade, String email, String tel, String matricula) {
        this.matricula = matricula;
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.tel = tel;
    }
    public Aluno (){
    }
}
