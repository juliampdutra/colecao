import com.sun.source.tree.CaseTree;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Teste02 {
    public static void main(String[] args) {
        Set<Aluno> lista = new HashSet<>();

        lista.add(new Aluno(557645, "Sistemas de Informação", "Julia Mendes"));
        lista.add(new Aluno(556683, "Administração", "Rebeca Berbert"));
        lista.add(new Aluno(556726, "Engenharia de Software", "Enzo Biloschycki"));
        lista.add(new Aluno(556161, "Ciência de Dados", "Lucas Vendramini"));
        lista.add(new Aluno(556695, "Cyber Security", "Gabriel José"));
        lista.add(new Aluno(557645, "Jogos", "Renan Lopes"));

        lista.forEach(aluno -> System.out.println(aluno));
    }
}
