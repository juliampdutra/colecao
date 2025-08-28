import java.util.Objects;

public class Aluno {
    public int getRm() {
        return rm;
    }

    public void setRm(int rm) {
        this.rm = rm;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    private int rm;
    private String nome;
    private String curso;

    public Aluno(int rm, String curso, String nome) {
        this.rm = rm;
        this.curso = curso;
        this.nome = nome;
    }

    @Override
    public String toString() {
        return String.format("RM = %d | %s | Curso = %s", rm, nome, curso);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Aluno aluno = (Aluno) o;
        return rm == aluno.rm && Objects.equals(nome, aluno.nome) && Objects.equals(curso, aluno.curso);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rm, nome, curso);
    }
}
