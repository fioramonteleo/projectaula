package Model;

import java.time.LocalDate;

public class Aulas {

    int id;
    private LocalDate data;
    private String presenca;

    String matricula;

    public Aulas(int id, LocalDate data, String presenca, String matricula) {
        this.id = id;
        this.data = data;
        this.presenca = presenca;
        this.matricula = matricula;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPresenca() {
        return presenca;
    }

    public void setPresenca(String presenca) {
        this.presenca = presenca;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Aula{" +
                "id=" + id +
                ", data=" + data +
                ", presenca='" + presenca + '\'' +
                '}';
    }
}
