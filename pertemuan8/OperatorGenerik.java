package pertemuan8;

public class OperatorGenerik {

    public static <T> void tukar(T[] data) {
        T temp = data[0];
        data[0] = data[1];
        data[1] = temp;
    }

    public static double bobot2(Kucing k1, Kucing k2) {
        return k1.getBobot() + k2.getBobot();
    }
}