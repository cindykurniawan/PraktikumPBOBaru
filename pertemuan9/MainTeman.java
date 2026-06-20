package pertemuan9;

public class MainTeman {
    public static void main(String[] args) {
        Teman t = new Teman();

        t.addNama("Budi");
        t.addNama("Ani");
        t.addNama("Budi");

        t.showTeman();

        System.out.println("Jumlah: " + t.getNbelm());
        System.out.println("Ada Budi? " + t.isMember("Budi"));
        System.out.println("Count Budi: " + t.countNama("Budi"));

        t.gantiNama("Ani", "Siti");
        t.showTeman();
    }
}