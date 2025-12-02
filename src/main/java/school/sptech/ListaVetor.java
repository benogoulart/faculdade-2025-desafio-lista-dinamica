package school.sptech;

import java.util.Arrays;

public class ListaVetor<T> {

    private T[] elements;
    private int numElements;

    public ListaVetor() {
        this.elements = (T[]) new Object[10];
        this.numElements = 0;
    }

    private void capacidadeGarantida(int minCapacity) {
        if (minCapacity > elements.length) {
            resize();
        }
    }

    private void resize() {
        int capacidadeAntiga = elements.length;
        int capacidadeNova = capacidadeAntiga + (capacidadeAntiga >> 1);
        this.elements = Arrays.copyOf(elements, capacidadeNova);
    }

    public boolean add(T element) {
        capacidadeGarantida(numElements + 1);
        elements[numElements++] = element;
        return true;
    }

    public boolean add(int index, T element) {
        if (index < 0 || index > numElements) {
            throw new IndexOutOfBoundsException(String.format("Índice inválido: %d. Tamanho atual: %d", index, numElements));
        }

        capacidadeGarantida(numElements + 1);

        for (int i = numElements; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        numElements++;
        return true;
    }

    public boolean addAll(T[] itemsToAdd) {
        if (itemsToAdd == null || itemsToAdd.length == 0) {
            return false;
        }

        capacidadeGarantida(numElements + itemsToAdd.length);

        for (int i = 0; i < itemsToAdd.length; i++) {
            elements[numElements + i] = itemsToAdd[i];
        }

        numElements += itemsToAdd.length;
        return true;
    }

    public T set(int index, T element) {
        if (index < 0 || index >= numElements) {
            throw new IndexOutOfBoundsException(String.format("Índice inválido: %d. Tamanho atual: %d", index, numElements));
        }

        T oldValue = elements[index];
        elements[index] = element;
        return oldValue;
    }

    public T get(int index) {
        if (index < 0 || index >= numElements) {
            throw new IndexOutOfBoundsException(String.format("Índice inválido: %d. Tamanho atual: %d", index, numElements));
        }
        return elements[index];
    }

    public int size() {
        return numElements;
    }

    public boolean isEmpty() {
        return numElements == 0;
    }

    public T remove(int index) {
        if (index < 0 || index >= numElements) {
            throw new IndexOutOfBoundsException(String.format("Índice inválido: %d. Tamanho atual: %d", index, numElements));
        }

        T removedElement = elements[index];

        for (int i = index; i < numElements - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[numElements - 1] = null;
        numElements--;

        return removedElement;
    }

    public boolean remove(T element) {
        int index = indexOf(element);
        if (index == -1) {
            return false;
        }

        remove(index);
        return true;
    }

    public void clear() {
        for (int i = 0; i < numElements; i++) {
            elements[i] = null;
        }
        numElements = 0;
    }

    public boolean contains(T element) {
        return indexOf(element) != -1;
    }

    public int indexOf(T element) {
        for (int i = 0; i < numElements; i++) {
            if (element == null) {
                if (elements[i] == null) {
                    return i;
                }
            } else {
                if (element.equals(elements[i])) {
                    return i;
                }
            }
        }
        return -1;
    }

    public int lastIndexOf(T element) {
        for (int i = numElements - 1; i >= 0; i--) {
            if (element == null) {
                if (elements[i] == null) {
                    return i;
                }
            } else {
                if (element.equals(elements[i])) {
                    return i;
                }
            }
        }
        return -1;
    }

    public void debug() {
        System.out.println(Arrays.toString(elements));
    }

    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(elements, numElements));
    }
}
