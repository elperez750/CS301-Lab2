package project2;

public class Sequence<E> {
    private E[] data;
    private int size;

    public Sequence() {
        this(10);
    }


    @SuppressWarnings("unchecked")
    public Sequence(int capacity) {
        this.data = (E[]) new Object[capacity];
        this.size = 0;
    }


    public int size() {
        return this.size;
    }

    @SuppressWarnings("unchecked")
    private void resize() {

        E[] newData = (E[]) new Object[this.data.length * 2];

        System.arraycopy(this.data, 0, newData, 0, this.size);

        this.data = newData;

    }

    public void append(E element) {
        if (this.size == this.data.length) {
            this.resize();

        }
        data[size] = element;
        size++;
    }

    public E get(int k) {
        if (k < 0 || k > this.size - 1) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        return data[k];
    }


    public void set(int k, E element) {
        if (k < 0 || k > this.size - 1) {
            throw new IndexOutOfBoundsException("Index out of bounds!");
        }

        data[k] = element;

    }

    public void printElements() {
        if (this.size == 0) {
            System.out.println("No data available");
        }
        for (int i = 0; i <= this.size - 1; i++) {
            System.out.print(data[i] + " ");
        }
    }

}
