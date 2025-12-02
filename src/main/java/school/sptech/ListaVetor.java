package school.sptech;

public class ListaVetor <T> {
    private T[] elements;
    private int numElements;

    public ListaVetor() {
        this.elements = (T[]) new Object[10];
        this.numElements = 0;
    }

    public boolean add (T element){
        if (elements.length == numElements){
            this.resize();
        }
        return true;
    }

    public boolean addIndex (int numElements, T element){
        if (elements.length == numElements){
            this.resize();
        }
        return true;
    }

    public void resize(){
        int tamanhoAntigo = elements.length;
        int tamanhoNovo = tamanhoAntigo + (tamanhoAntigo >> 1);
        T[] novoVetor = (T[]) new Object[tamanhoNovo];
        for (int i = 0; i < elements.length; i++) {
             novoVetor[i] = elements[i];
        }

        novoVetor[numElements++] = (T) elements;
    }
}
