public class Perawat extends TenagaMedis {
    private String shift;
    private String unit;

    public Perawat(String id, String nama, String jenisKelamin, String shift) {
        super(id, nama, jenisKelamin);
        this.shift = shift;
        this.unit = "Keperawatan";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println(" | PERAWAT | Shift: " + shift + " | Unit: " + unit);
    }

    public void bantuDokter() {
        System.out.println("Perawat membantu dokter.");
    }

    public void cekVital() {
        System.out.println("Perawat mengecek tensi.");
    }
}