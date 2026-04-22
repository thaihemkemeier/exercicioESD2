public class EditorTexto {

    Pilha pilhaDesfazer = new Pilha(10);
    Pilha pilhaRefazer  = new Pilha(10);
    String texto = "";

    public void inserirTexto(String novo) {
        pilhaDesfazer.empilhar(texto); 
        pilhaRefazer.limpar();       
        texto = texto + novo;
        System.out.println("[inserir]  \"" + texto + "\"");
    }

    public void desfazer() {
        if (pilhaDesfazer.estaVazia()) {
            System.out.println("[desfazer] nada para desfazer.");
            return;
        }
        pilhaRefazer.empilhar(texto);
        texto = pilhaDesfazer.desempilhar();
        System.out.println("[desfazer] \"" + texto + "\"");
    }

    public void refazer() {
        if (pilhaRefazer.estaVazia()) {
            System.out.println("[refazer]  nada para refazer.");
            return;
        }
        pilhaDesfazer.empilhar(texto);
        texto = pilhaRefazer.desempilhar();
        System.out.println("[refazer]  \"" + texto + "\"");
    }

    public static void main(String[] args) {
        EditorTexto e = new EditorTexto();

        e.inserirTexto("Ola");         
        e.inserirTexto(", mundo");    
        e.inserirTexto("!");           

        e.desfazer();                 
        e.refazer();                

        e.inserirTexto(" Tudo bem?");  
        e.refazer();                  

        e.desfazer();                 
        e.desfazer();
        e.desfazer();
        e.desfazer();                 
    }
}