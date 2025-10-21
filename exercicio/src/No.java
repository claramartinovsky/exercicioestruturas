import java.util.ArrayList;
import java.util.List;

public class No {
    String valor;
    List<No> filhos;

    public No(String valor){
        this.valor = valor;
        this.filhos = new ArrayList<>();
    }

    public void adicionarFilho(No filho) {
        filhos.add(filho);
    }

    public void mostrar(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        System.out.println(valor);
        for (No filho : filhos) {
            filho.mostrar(nivel + 1);
        }
    }
}
