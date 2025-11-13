public class Barang {
    private String nama;
    private int jumlah;
    private int harga;

    public Barang(String nama, int jumlah, int harga) {
        this.nama = nama;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public int getSubtotal() {
        return jumlah * harga;
    }

    public String getNama() {
        return nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getHarga() {
        return harga;
    }
}
