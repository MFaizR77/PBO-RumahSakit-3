package id.ac.polban.model;
public class Pasien extends Person {
    private String penyakit;
    private static int totalPasien = 0;

    public Pasien(String nama, String penyakit, int umur) {
        super(nama, umur); // Menggunakan super untuk memanggil constructor parent
        this.penyakit = penyakit;
        totalPasien++;
    }

    public static int getTotalPasien() {
        return totalPasien;
    }

    public static boolean isValidUmur(int umur) {
        return umur >= 1 && umur <= 120;
    }

    public String getPenyakit() {
        return penyakit;
    }

    public void setPenyakit(String penyakit) {
        this.penyakit = penyakit;
    }

    // Override method setUmur dari parent class
    @Override
    public void setUmur(int umur) {
        if (isValidUmur(umur)) {
            super.setUmur(umur); // Menggunakan super untuk memanggil method parent
        }
    }

    // Override toString dari parent class
    @Override
    public String toString() {
        return "Pasien{" +
                "nama='" + nama + '\'' +
                ", penyakit='" + penyakit + '\'' +
                ", umur=" + umur +
                ", kategori='" + getKategoriUmur() + '\'' +
                '}';
    }
}