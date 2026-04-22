public class Fila {

    String[] vetor;
    int inicio  = 0;
    int fim     = 0;
    int tamanho = 0;

    public Fila(int capacidade) {
        vetor = new String[capacidade];
    }

    public void enfileirar(String valor) {
        if (tamanho == vetor.length) {
            System.out.println("Fila cheia!");
            return;
        }
        vetor[fim] = valor;
        fim = (fim + 1) % vetor.length;
        tamanho++;
    }

    public String desenfileirar() {
        if (tamanho == 0) {
            System.out.println("Fila vazia!");
            return null;
        }
        String valor = vetor[inicio];
        vetor[inicio] = null;
        inicio = (inicio + 1) % vetor.length;
        tamanho--;
        return valor;
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public static void main(String[] args) {
        Fila f = new Fila(3);

        System.out.println("Vazia? " + f.estaVazia()); 

        f.enfileirar("A");
        f.enfileirar("B");
        f.enfileirar("C");
        f.enfileirar("D"); 

        System.out.println(f.desenfileirar()); 
        System.out.println(f.desenfileirar()); 
        System.out.println(f.desenfileirar());
        System.out.println(f.desenfileirar()); 

        System.out.println("Vazia? " + f.estaVazia()); 
    }
}