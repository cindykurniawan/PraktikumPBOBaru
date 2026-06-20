package pertemuan8;

public class Kucing extends Anabul {
    double bobot;

    public Kucing(double bobot) {
        this.bobot = bobot;
    }

    public double getBobot() {
        return bobot;
    }

    public void suara() {
        System.out.println("Meong");
    }
}