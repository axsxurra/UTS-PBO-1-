public class Pasien {
    private String nama;
    private int umur;          
    private String keluhan;
    private String diagnosa;    

    public Pasien(String nama, int umur, String keluhan) {
        this.nama = nama;
        this.umur = umur;
        this.keluhan = keluhan;
        this.diagnosa = "Belum diperiksa"; 
    }

    public String getNama() { return nama; }
    public int getUmur() { return umur; }
    public String getKeluhan() { return keluhan; }
    
    // Setter untuk Diagnosa (Encapsulation)
    public void setDiagnosa(String diagnosa) {
        this.diagnosa = diagnosa;
    }

    public String getDiagnosa() { return diagnosa; }

    public void ambilAntrian() {
        System.out.println("Pasien mengambil nomor antrian.");
    }
}