public class Dokter extends TenagaMedis {
    private String spesialis;
    private String shift;

    public Dokter(String id, String nama, String jenisKelamin, String spesialis, String shift) {
        super(id, nama, jenisKelamin);
        this.spesialis = spesialis;
        this.shift = shift;
    }

    public String getShift() { return shift; }

    public void setSpesialis(String spesialis) { 
        this.spesialis = spesialis; 
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | DOKTER | Shift: " + shift + " | Spesialis: " + spesialis);
    }

    // 1. Periksa Fisik
    public void periksaPasien(Pasien pasien) {
        System.out.println("Dr. " + this.getNama() + " sedang memeriksa diagnosa " + pasien.getNama() + "...");
        System.out.println("   Keluhan: " + pasien.getKeluhan());
    }

    // 2. Memberikan Diagnosa 5
    public void diagnosaPasien(Pasien pasien, String diagnosaDokter) {
        pasien.setDiagnosa(diagnosaDokter); // Simpan ke object pasien
        System.out.println("   -> Diagnosa Dokter: " + diagnosaDokter);
    }

    // 3. Resep Obat + Dosis 
    public void tulisResep(Pasien pasien, String namaObat, String aturanPakai) {
        System.out.println("   -> Dr. " + this.getNama() + " meresepkan: " + namaObat);
        System.out.println("      Aturan Pakai: " + aturanPakai);
        System.out.println("      (Diberikan kepada pasien usia " + pasien.getUmur() + " tahun)");
    }
}