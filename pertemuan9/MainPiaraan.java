package pertemuan9;

public class MainPiaraan {
    public static void main(String[] args) {

        Piaraan p = new Piaraan();

        p.enqueueAnabul(new Kucing("Kitty", 3.5));
        p.enqueueAnabul(new Anjing("Doggy"));
        p.enqueueAnabul(new Burung("Birdy"));
        p.enqueueAnabul(new Kucing("Mimi", 2.0));

        p.showAnabul();

        System.out.println("Jumlah: " + p.getNbelm());
        System.out.println("Kucing: " + p.countKucing());
        System.out.println("Total Bobot Kucing: " + p.bobotKucing());

        p.showJenisAnabul();

        System.out.println("Ambil: " + p.dequeueAnabul().getNama());
        p.showAnabul();
    }
}
