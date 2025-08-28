import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste01 {
    public static void main(String[] args) {

        List<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno(557645, "Sistemas de Informação", "Julia Mendes"));
        lista.add(new Aluno(556683, "Administração", "Rebeca Berbert"));
        lista.add(new Aluno(556726, "Engenharia de Software", "Enzo Biloschycki"));
        lista.add(new Aluno(556161, "Ciência de Dados", "Lucas Vendramini"));
        lista.add(new Aluno(556695, "Cyber Security", "Gabriel José"));

        lista.forEach(aluno -> System.out.println(aluno));

        lista.sort(Comparator.comparing(Aluno::getNome)
                .thenComparing(Aluno::getCurso));

        System.out.println();
        lista.forEach(aluno -> {
            System.out.println(aluno);
        });
    }
}
