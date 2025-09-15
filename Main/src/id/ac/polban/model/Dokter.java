package id.ac.polban.model;

public class Dokter extends Person {
    private String spesialis;
    private static int totalDokter = 0;

    public Dokter(String namaDokter, String spesialis, int umur) {
        super(namaDokter, umur); // Menggunakan super untuk memanggil constructor parent
        this.spesialis = spesialis;
        totalDokter++;
    }

    public static int getTotalDokter() {
        return totalDokter;
    }

    public static boolean isValidSpesialis(String spesialis) {
        return spesialis.equals("Umum") ||
                spesialis.equals("THT") ||
                spesialis.equals("Penyakit Dalam");
    }

    public String getNamaDokter() {
        return super.getNama(); // Menggunakan super untuk memanggil method parent
    }

    public String getSpesialis() {
        return spesialis;
    }

    public void setNamaDokter(String namaDokter) {
        super.setNama(namaDokter); // Menggunakan super
    }

    public void setSpesialis(String spesialis) {
        if (isValidSpesialis(spesialis)) {
            this.spesialis = spesialis;
        }
    }

    // Override method setUmur dari parent class
    @Override
    public void setUmur(int umur) {
        if (umur >= 25 && umur <= 70) { // Dokter harus berumur 25-70
            super.setUmur(umur);
        }
    }

    public void periksaPasien(Pasien pasien) {
        System.out.println("\n" + " HASIL PEMERIKSAAN".indent(5));
        System.out.println("=" .repeat(40));
        System.out.println(" Dokter: " + this.getNamaDokter());
        System.out.println(" Spesialis: " + this.spesialis);
        System.out.println(" Pasien: " + pasien.getNama());
        System.out.println(" Umur: " + pasien.getUmur() + " tahun (" + pasien.getKategoriUmur() + ")");
        System.out.println(" Keluhan: " + pasien.getPenyakit());
        System.out.println(" Pemeriksaan selesai. Resep telah diberikan.");
        System.out.println("=" .repeat(40));
    }

    // Override toString dari parent class
    @Override
    public String toString() {
        return "Dokter{" +
                "nama='" + nama + '\'' +
                ", umur=" + umur +
                ", spesialis='" + spesialis + '\'' +
                '}';
    }
}