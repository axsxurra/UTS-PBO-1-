import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<TenagaMedis> daftar = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Dokter dan Perawat awal
        daftar.add(new Dokter("D1", "Drs.Budi", "L", "Psikologi", "Pagi"));
        daftar.add(new Dokter("D2", "Drs.Tirta versi cewek", "P", "Umum", "Sore"));
        daftar.add(new Perawat("P1", "Siti", "P", "Pagi"));

        int pil;
        do {
            System.out.println("\n=== KLINIK GOKIL ===");
            System.out.println("1. Tambah Pegawai");
            System.out.println("2. Tampilkan Semua");
            System.out.println("3. Cari ID");
            System.out.println("4. Ubah Data Dokter");
            System.out.println("5. PERIKSA PASIEN");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pil = scanner.nextInt();
            scanner.nextLine(); 

            switch (pil) {
                case 1: tambah(); break;
                case 2: tampil(); break;
                case 3: cari(); break;
                case 4: ubah(); break;
                case 5: simulasi(); break;
                case 0: System.out.println("Selesai."); break;
            }
        } while (pil != 0);
    }

    static void tambah() {
        System.out.print("1. Dokter, 2. Perawat: ");
        int jenis = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("ID: "); String id = scanner.nextLine();
        System.out.print("Nama: "); String nama = scanner.nextLine();
        System.out.print("Gender (L/P): "); String gen = scanner.nextLine().toUpperCase();
        System.out.print("Shift (Pagi/Sore/Malam): "); String shift = scanner.nextLine();

        if (jenis == 1) {
            System.out.print("Spesialis: "); String spes = scanner.nextLine();
            daftar.add(new Dokter(id, nama, gen, spes, shift));
        } else {
            daftar.add(new Perawat(id, nama, gen, shift));
        }
        System.out.println("Data tersimpan.");
    }

    static void tampil() {
        for (TenagaMedis t : daftar) t.tampilkanInfo();
    }

    static void cari() {
        System.out.print("ID dicari: ");
        String cari = scanner.nextLine();
        for (TenagaMedis t : daftar) {
            if (t.getId().equalsIgnoreCase(cari)) {
                t.tampilkanInfo();
                return;
            }
        }
        System.out.println("Ga nemu.");
    }

    static void ubah() {
        System.out.print("ID Dokter: ");
        String id = scanner.nextLine();
        for (TenagaMedis t : daftar) {
            if (t.getId().equalsIgnoreCase(id) && t instanceof Dokter) {
                System.out.print("Spesialis Baru: ");
                ((Dokter)t).setSpesialis(scanner.nextLine());
                System.out.println("Berhasil.");
                return;
            }
        }
        System.out.println("Bukan dokter/ga ada.");
    }

    static void simulasi() {
        // SHIFT
        System.out.print("\nIngin periksa di shift apa? (Pagi/Sore/Malam): ");
        String shiftDipilih = scanner.nextLine();

        System.out.println("--- DOKTER TERSEDIA (" + shiftDipilih + ") ---");
        boolean adaDokter = false;
        for (TenagaMedis t : daftar) {
            if (t instanceof Dokter) {
                Dokter d = (Dokter) t;
                if (d.getShift().equalsIgnoreCase(shiftDipilih)) {
                    d.tampilkanInfo();
                    adaDokter = true;
                }
            }
        }

        if (!adaDokter) {
            System.out.println("Tidak ada dokter di shift ini.");
            return;
        }

        // PILIH DOKTER
        System.out.print("\nMasukkan ID Dokter pilihan: ");
        String idDok = scanner.nextLine();
        
        Dokter drTugas = null;
        for (TenagaMedis t : daftar) {
            if (t instanceof Dokter && t.getId().equalsIgnoreCase(idDok)) {
                if (((Dokter)t).getShift().equalsIgnoreCase(shiftDipilih)) {
                    drTugas = (Dokter) t;
                }
            }
        }

        if (drTugas == null) { System.out.println("ID salah."); return; }

        // ISI DATA PASIEN
        System.out.println("\n--- DATA PASIEN ---");
        System.out.print("Nama Pasien : "); String np = scanner.nextLine();
        System.out.print("Umur        : "); int up = scanner.nextInt(); scanner.nextLine(); // Tambah Umur
        System.out.print("Keluhan     : "); String kp = scanner.nextLine();
        
        Pasien p = new Pasien(np, up, kp);
        
        // 4. PROSES PERIKSA
        System.out.println("\n--- PROSES PERIKSA ---");
        drTugas.periksaPasien(p);

        // 5. DIAGNOSA DOKTER
        System.out.print("Diagnosa Dokter (Hasil Periksa): ");
        String hasilDiagnosa = scanner.nextLine();
        drTugas.diagnosaPasien(p, hasilDiagnosa);
        
        // 6. RESEP OBAT,DOSIS
        System.out.print("\n--- RESEP OBAT ---");
        System.out.print("\nNama Obat: "); String obat = scanner.nextLine();
        System.out.print("Aturan Pakai (misal 3x1): "); String dosis = scanner.nextLine();
        
        drTugas.tulisResep(p, obat, dosis);
    }
}