public class Arvore {
    
    private No raiz;

    public Arvore(){
        this.raiz = null;
    }

    public void inserir(String valor) {
        No novoNo = new No(valor);
        if (raiz == null) {
            raiz = novoNo; 
        } else {
            raiz.adicionarFilho(novoNo); 
        }
    }

    public void mostrarNaOrdem() {
        if (raiz != null) {
            raiz.mostrar(0);
        } else {
            System.out.println("Árvore vazia");
        }
    }
}
