import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan jumlah jenis barang: ");
        int n = in.nextInt();
        in.nextLine();

        Transaksi transaksi = new Transaksi(n);

        for (int i = 0; i < n; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            System.out.print("Nama barang: ");
            String nama = in.nextLine();
            System.out.print("Jumlah barang: ");
            int jumlah = in.nextInt();
            System.out.print("Harga satuan: ");
            int harga = in.nextInt();
            in.nextLine();

            Barang barang = new Barang(nama, jumlah, harga);
            transaksi.tambahBarang(barang);
        }

        
        System.out.println("\n========== FILKOMMART ==========");
        for (int i = 0; i < transaksi.getJumlahBarang(); i++) {
            Barang b = transaksi.getDaftarBarang()[i];
            System.out.printf("%s\n%d x Rp.%d = Rp.%d\n",
                    b.getNama(), b.getJumlah(), b.getHarga(), b.getSubtotal());
        }
        System.out.println("==================================");
        System.out.printf("Total Belanja : Rp.%d\n", transaksi.getTotal());
        System.out.println("==================================");
        System.out.println("Terima Kasih Telah Berbelanja!");

        in.close();
    }
}
