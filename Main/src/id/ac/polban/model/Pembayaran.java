package id.ac.polban.model;

public class Pembayaran {
    private int biaya;
    private static int totalTransaksi = 0;
    private static int totalPendapatan = 0;

    public Pembayaran(int biaya) {
        this.biaya = biaya;
    }

    public static int getTotalTransaksi() {
        return totalTransaksi;
    }

    public static int getTotalPendapatan() {
        return totalPendapatan;
    }

    public static void resetStatistik() {
        totalTransaksi = 0;
        totalPendapatan = 0;
    }

    public int getBiaya() {
        return biaya;
    }

    public void setBiaya(int biaya) {
        this.biaya = biaya;
    }

    public void bayar(Pasien pasien, Dokter dokter) {
        totalTransaksi++;
        totalPendapatan += biaya;

        System.out.println("Pasien " + pasien.getNama() + " membayar biaya sebesar Rp" + String.format("%,d", biaya));
        cetakStruk(pasien, dokter);
    }

    private void cetakStruk(Pasien pasien, Dokter dokter) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("           STRUK PEMBAYARAN");
        System.out.println("           RUMAH SAKIT ABC");
        System.out.println("=".repeat(40));
        System.out.println("-".repeat(40));
        System.out.println("Nama Pasien    : " + pasien.getNama());
        System.out.println("Umur Pasien    : " + pasien.getUmur() + " tahun");
        System.out.println("Kategori Pasien: " + pasien.getKategoriUmur());
        System.out.println("Penyakit       : " + pasien.getPenyakit());
        System.out.println("Dokter         : " + dokter.getNamaDokter());
        System.out.println("Spesialis      : " + dokter.getSpesialis());
        System.out.println("-".repeat(40));
        System.out.println("Biaya Konsultasi : Rp" + String.format("%,d", biaya));
        System.out.println("Status          : LUNAS");
        System.out.println("No. Transaksi   : " + totalTransaksi);
        System.out.println("=".repeat(40));
        System.out.println("    Terima kasih atas kunjungan Anda");
        System.out.println("         Semoga lekas sembuh!");
        System.out.println("=".repeat(40));
    }

    @Override
    public String toString() {
        return "Pembayaran{" +
                "biaya=" + biaya +
                '}';
    }
}