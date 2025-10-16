import java.util.ArrayList;
import java.util.List;

public class Ordenacao {

    private int buscaMenor(List<Integer> lista) {
        int menor = lista.get(0);
        int menor_indice = 0;
        for (int i = 1; i < lista.size(); i++) {
            if (lista.get(i) < menor) {
                menor = lista.get(i);
                menor_indice = i;
            }
        }
        return menor_indice; // retorna 3
    }

    public List<Integer> ordenacaoPorSelecao(List<Integer> lista) {
        List<Integer> listaOrdenada = new ArrayList<>();
        while (!lista.isEmpty()) {
            int menor = buscaMenor(lista);
            listaOrdenada.add(lista.remove(menor));
        }
        return listaOrdenada;
    }

}
