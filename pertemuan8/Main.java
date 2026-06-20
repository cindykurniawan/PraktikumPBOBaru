package pertemuan8;

public class Main {
    public static void main(String[] args) {

        // DATUM
        Datum<Anabul> d = new Datum<>();
        d.setIsi(new Kucing(3.5));
        d.getIsi().suara();

        // TUKAR INTEGER
        Integer[] angka = {3, 6};
        OperatorGenerik.tukar(angka);
        System.out.println(angka[0] + " " + angka[1]);

        // TUKAR STRING
        String[] teks = {"A", "B"};
        OperatorGenerik.tukar(teks);
        System.out.println(teks[0] + " " + teks[1]);

        // TUKAR ANABUL
        Anabul[] hewan = {new Kucing(2), new Anjing()};
        OperatorGenerik.tukar(hewan);
        hewan[0].suara();

        // BOBOT
        Kucing k1 = new Anggora(2.5);
        Kucing k2 = new KembangTelon(3.0);
        System.out.println(OperatorGenerik.bobot2(k1, k2));

        // DATA GENERIK
        Data<Anabul> data = new Data<>();
        data.setIsi(0, new Kucing(4));
        data.setIsi(1, new Anjing());

        data.getIsi(0).suara();
        data.getIsi(1).suara();

        System.out.println("Jumlah: " + data.getSize());
    }
}