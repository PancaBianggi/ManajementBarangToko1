import java.util.ArrayList;

public class TokoManager {
    // Attribute - ArrayList untuk menyimpan banyak object Barang
    private ArrayList<Barang> daftarBarang;

    // Constructor - inisialisasi ArrayList kosong
    public TokoManager() {
        daftarBarang = new ArrayList<>();
    }

    // Method untuk menambah barang baru ke dalam ArrayList
    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
        System.out.println("\nBarang berhasil ditambahkan!");
    }

    // Method untuk menampilkan semua barang dalam format tabel
    public void lihatDaftarBarang() {
        // Cek apakah ArrayList kosong
        if (daftarBarang.isEmpty()) {
            System.out.println("\nDaftar barang kosong!");
            return;
        }

        System.out.println("\n=== DAFTAR BARANG ===");
        System.out.println("┌──────────┬────────────────────┬────────────┬──────────┬────────┐");
        System.out.println("│ Kode     │ Nama Barang        │ Kategori   │ Harga    │ Stok   │");
        System.out.println("├──────────┼────────────────────┼────────────┼──────────┼────────┤");
        
        // Loop untuk menampilkan setiap barang
        for (Barang barang : daftarBarang) {
            System.out.printf("│ %-8s │ %-18s │ %-10s │ %-8.0f │ %-6d │%n",
                barang.getKodeBarang(),
                barang.getNamaBarang(),
                barang.getKategori(),
                barang.getHarga(),
                barang.getStok());
        }
        
        System.out.println("└──────────┴────────────────────┴────────────┴──────────┴────────┘");
        System.out.println("Total: " + daftarBarang.size() + " barang");
    }

    // Method untuk mencari dan mengembalikan object Barang berdasarkan kode
    public Barang getBarang(String kode) {
        // Loop untuk mencari barang dengan kode yang sesuai
        for (Barang barang : daftarBarang) {
            if (barang.getKodeBarang().equalsIgnoreCase(kode)) {
                return barang; // Mengembalikan object Barang jika ditemukan
            }
        }
        return null; // Mengembalikan null jika tidak ditemukan
    }

    // Method untuk menghapus barang berdasarkan kode
    public boolean hapusBarang(String kode) {
        Barang barang = getBarang(kode); // Cari barang dulu
        if (barang != null) {
            daftarBarang.remove(barang); // Hapus dari ArrayList
            return true; // Berhasil dihapus
        }
        return false; // Gagal dihapus (barang tidak ditemukan)
    }
}