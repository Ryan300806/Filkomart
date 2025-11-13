public class Transaksi {
    private Barang[] daftarBarang;
    private int jumlahBarang;

    public Transaksi(int n) {
        daftarBarang = new Barang[n];
        jumlahBarang = 0;
    }

    public void tambahBarang(Barang barang) {
        if (jumlahBarang < daftarBarang.length) {
            daftarBarang[jumlahBarang] = barang;
            jumlahBarang++;
        }
    }

    public Barang[] getDaftarBarang() {
        return daftarBarang;
    }

    public int getTotal() {
        int total = 0;
        for (int i = 0; i < jumlahBarang; i++) {
            total += daftarBarang[i].getSubtotal();
        }
        return total;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }
}
