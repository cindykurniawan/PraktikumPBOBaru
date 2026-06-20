package pertemuan8;

public class Data<T> {
    private T[] ruang;
    private int banyak;

    @SuppressWarnings("unchecked")
    public Data() {
        ruang = (T[]) new Object[100];
        banyak = 0;
    }

    public void setIsi(int index, T nilai) {
        ruang[index] = nilai;
        banyak++;
    }

    public T getIsi(int index) {
        return ruang[index];
    }

    public int getSize() {
        return banyak;
    }
}
