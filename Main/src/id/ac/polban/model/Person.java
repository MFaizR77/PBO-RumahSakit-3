package id.ac.polban.model;

public class Person {
    protected String nama;
    protected int umur;

    public Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    public String getKategoriUmur() {
        if (umur < 12) return "Anak-anak";
        if (umur < 18) return "Remaja";
        if (umur < 60) return "Dewasa";
        return "Lansia";
    }

    @Override
    public String toString() {
        return "Person{" +
                "nama='" + nama + '\'' +
                ", umur=" + umur +
                '}';
    }
}
