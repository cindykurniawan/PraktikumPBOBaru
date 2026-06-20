package pertemuan9;

import java.util.*;

public class Teman {
    private int nbelm;
    private List<String> Lnama;

    public Teman() {
        Lnama = new ArrayList<>();
        nbelm = 0;
    }

    public int getNbelm() {
        return nbelm;
    }

    public String getNama(int i) {
        return Lnama.get(i);
    }

    public void setNama(int i, String nama) {
        Lnama.set(i, nama);
    }

    public void addNama(String nama) {
        Lnama.add(nama);
        nbelm++;
    }

    public void delNama(String nama) {
        Lnama.remove(nama);
        nbelm--;
    }

    public boolean isMember(String nama) {
        return Lnama.contains(nama);
    }

    public void gantiNama(String lama, String baru) {
        int i = Lnama.indexOf(lama);
        if(i != -1) {
            Lnama.set(i, baru);
        }
    }

    public int countNama(String nama) {
        int count = 0;
        for(String n : Lnama) {
            if(n.equals(nama)) count++;
        }
        return count;
    }

    public void showTeman() {
        for(String n : Lnama) {
            System.out.println(n);
        }
    }
}