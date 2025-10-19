public class Barang {
    // Attribute (private untuk encapsulation)
    private String kodeBarang;
    private String namaBarang;
    private String kategori;
    private double harga;
    private int stok;

    // Constructor - dipanggil saat membuat object baru
    public Barang(String kodeBarang, String namaBarang, String kategori, double harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter methods - untuk mengakses attribute private dari luar class
    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getKategori() {
        return kategori;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Method untuk menampilkan informasi barang
    public void tampilkanInfo() {
        System.out.println("Kode     : " + kodeBarang);
        System.out.println("Nama     : " + namaBarang);
        System.out.println("Kategori : " + kategori);
        System.out.println("Harga    : " + harga);
        System.out.println("Stok     : " + stok);
    }
}