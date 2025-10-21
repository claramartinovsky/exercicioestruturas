public class Main {
    public static void main(String[] args) {
        
        No raiz = new No("C:");
        No b = new No("Windows");
        No c = new No("bin");
        No d = new No("Usuário");
        No e = new No("Downloads");
        No f = new No("Musicas");
        No g = new No("Imagens");
        No h = new No("Videos");
        No i = new No("ArqProgramas");

        raiz.adicionarFilho(b);
        b.adicionarFilho(c);
        raiz.adicionarFilho(d);
        d.adicionarFilho(e);
        d.adicionarFilho(f);
        d.adicionarFilho(g);
        d.adicionarFilho(h);
        raiz.adicionarFilho(i);

        raiz.mostrar(0);
    }
}
