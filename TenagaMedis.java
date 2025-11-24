public class TenagaMedis {
    private String id;
    private String nama;
    private String jenisKelamin; 

    public TenagaMedis(String id, String nama, String jenisKelamin) {
        this.id = id;
        this.nama = nama;
        this.jenisKelamin = jenisKelamin;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getJenisKelamin() { return jenisKelamin; }

    public void absen() {
        System.out.println(nama + " hadir.");
    }

    public void cekStatus() {
        System.out.println("Status: Aktif.");
    }
    
    public void tampilkanInfo() {
        System.out.print("ID: " + id + " | " + nama + " (" + jenisKelamin + ")");
    }
}