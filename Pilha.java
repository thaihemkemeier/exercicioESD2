public class Pilha {

    String[] vetor;
    int topo = -1;

    public Pilha(int capacidade) {
        vetor = new String[capacidade];
    }

    public void empilhar(String valor) {
        if (topo == vetor.length - 1) {
            System.out.println("Pilha cheia!");
            return;
        }
        topo++;
        vetor[topo] = valor;
    }

    public String desempilhar() {
        if (topo == -1) {
            System.out.println("Pilha vazia!");
            return null;
        }
        String valor = vetor[topo];
        vetor[topo] = null;
        topo--;
        return valor;
    }

    public boolean estaVazia() {
        return topo == -1;
    }

    public void limpar() {
        for (int i = 0; i <= topo; i++) vetor[i] = null;
        topo = -1;
    }

    public static void main(String[] args) {
        Pilha p = new Pilha(3);

        System.out.println("Vazia? " + p.estaVazia());

        p.empilhar("A");
        p.empilhar("B");
        p.empilhar("C");
        p.empilhar("D"); 

        System.out.println(p.desempilhar()); 
        System.out.println(p.desempilhar());
        System.out.println(p.desempilhar());
        System.out.println(p.desempilhar()); 

        System.out.println("Vazia? " + p.estaVazia());
    }
}