public class FilaImpressao {

    static class Documento {
        String nome;
        int tamanho;

        Documento(String nome, int tamanho) {
            this.nome    = nome;
            this.tamanho = tamanho;
        }
    }

    Documento[] vetor;
    int inicio               = 0;
    int fim                  = 0;
    int quantidadeDocumentos = 0;

    public FilaImpressao(int capacidade) {
        vetor = new Documento[capacidade];
    }

    public void adicionarDocumento(Documento doc) {
        if (quantidadeDocumentos == vetor.length) {
            System.out.println("Fila cheia!");
            return;
        }
        vetor[fim] = doc;
        fim = (fim + 1) % vetor.length;
        quantidadeDocumentos++;
        System.out.println("Adicionado:  " + doc.nome + " (" + doc.tamanho + "KB)");
    }

    public void imprimirProximo() {
        if (quantidadeDocumentos == 0) {
            System.out.println("Sem documentos na fila.");
            return;
        }
        Documento doc = vetor[inicio];
        vetor[inicio] = null;
        inicio = (inicio + 1) % vetor.length;
        quantidadeDocumentos--;
        System.out.println("Imprimindo:  " + doc.nome + " (" + doc.tamanho + "KB)");
    }

    public void mostrarFila() {
        if (quantidadeDocumentos == 0) {
            System.out.println("Fila vazia.");
            return;
        }
        System.out.println("--- Fila (" + quantidadeDocumentos + " doc(s)) ---");
        for (int i = 0; i < quantidadeDocumentos; i++) {
            Documento doc = vetor[(inicio + i) % vetor.length];
            System.out.println("  " + (i + 1) + ". " + doc.nome + " (" + doc.tamanho + "KB)");
        }
    }

    public static void main(String[] args) {
        FilaImpressao fila = new FilaImpressao(5);

        fila.adicionarDocumento(new Documento("Relatorio.pdf", 512));
        fila.adicionarDocumento(new Documento("Contrato.docx", 128));
        fila.adicionarDocumento(new Documento("Slides.pptx",  2048));

        fila.mostrarFila();

        fila.imprimirProximo();
        fila.imprimirProximo();

        fila.mostrarFila();

        fila.adicionarDocumento(new Documento("Ata.docx", 32));
        fila.mostrarFila();

        fila.imprimirProximo();
        fila.imprimirProximo();
        fila.imprimirProximo(); 
    }
}