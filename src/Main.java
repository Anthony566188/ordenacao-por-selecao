import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Ordenacao ordenacao = new Ordenacao();
        List<Integer> lista = new ArrayList<>();

        lista.add(5);
        lista.add(3);
        lista.add(6);
        lista.add(2);
        lista.add(10);

        System.out.println(ordenacao.ordenacaoPorSelecao(lista));
    }
}