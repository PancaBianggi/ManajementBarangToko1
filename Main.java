import java.util.Scanner;

public class Main {
    // Static variable - bisa diakses oleh semua method tanpa membuat object
    private static Scanner scanner = new Scanner(System.in);
    private static TokoManager tokoManager = new TokoManager();
    private static boolean running = true;

    // Method main - titik awal eksekusi program
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  SELAMAT DATANG DI APLIKASI           ║");
        System.out.println("║  MANAJEMEN BARANG TOKO                ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Loop utama program - berjalan selama running = true
        while (running) {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            
            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine(); // Membersihkan newline dari buffer
                prosesMenu(pilihan);
            } catch (Exception e) {
                System.out.println("\n⚠ Input tidak valid! Masukkan angka 1-4.");
                scanner.nextLine(); // Membersihkan buffer jika ada error
            }
        }

        scanner.close();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  Terima kasih telah menggunakan       ║");
        System.out.println("║  Aplikasi Manajemen Barang Toko!      ║");
        System.out.println("╚════════════════════════════════════════╝");
    }

    // Method untuk menampilkan menu utama
    private static void tampilkanMenu() {
        System.out.println("\n===== APLIKASI MANAJEMEN BARANG TOKO =====");
        System.out.println("1. Tambah Barang");
        System.out.println("2. Lihat Daftar Barang");
        System.out.println("3. Hapus Barang");
        System.out.println("4. Keluar");
        System.out.println("==========================================");
    }

    // Method untuk memproses pilihan menu yang dipilih user
    private static void prosesMenu(int pilihan) {
        switch (pilihan) {
            case 1:
                menuTambahBarang();
                break;
            case 2:
                tokoManager.lihatDaftarBarang();
                break;
            case 3:
                menuHapusBarang();
                break;
            case 4:
                running = false; // Mengubah flag untuk menghentikan loop
                break;
            default:
                System.out.println("\n⚠ Pilihan tidak valid! Pilih menu 1-4.");
        }
    }

    // Method untuk menangani proses tambah barang
    private static void menuTambahBarang() {
        System.out.println("\n=== TAMBAH BARANG BARU ===");
        
        System.out.print("Kode Barang    : ");
        String kode = scanner.nextLine();
        
        System.out.print("Nama Barang    : ");
        String nama = scanner.nextLine();
        
        System.out.print("Kategori       : ");
        String kategori = scanner.nextLine();
        
        System.out.print("Harga          : ");
        double harga = scanner.nextDouble();
        
        System.out.print("Stok Awal      : ");
        int stok = scanner.nextInt();
        scanner.nextLine(); // Membersihkan newline

        // Membuat object Barang baru
        Barang barang = new Barang(kode, nama, kategori, harga, stok);
        
        // Menambahkan ke TokoManager
        tokoManager.tambahBarang(barang);
    }

    // Method untuk menangani proses hapus barang
    private static void menuHapusBarang() {
        System.out.println("\n=== HAPUS BARANG ===");
        System.out.print("Masukkan Kode Barang: ");
        String kode = scanner.nextLine();

        // Mencari barang berdasarkan kode
        Barang barang = tokoManager.getBarang(kode);
        
        if (barang == null) {
            System.out.println("\n⚠ Barang dengan kode '" + kode + "' tidak ditemukan!");
            return;
        }

        // Menampilkan detail barang yang akan dihapus
        System.out.println("\nData Barang:");
        barang.tampilkanInfo();
        
        // Konfirmasi penghapusan
        System.out.print("\nYakin ingin menghapus barang ini? (Y/N): ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("Y")) {
            if (tokoManager.hapusBarang(kode)) {
                System.out.println("\n✓ Barang berhasil dihapus!");
            } else {
                System.out.println("\n⚠ Gagal menghapus barang!");
            }
        } else {
            System.out.println("\n✗ Penghapusan dibatalkan.");
        }
    }
}