public class restoranJawa {
    public static void main(String[] args) {
        String namaRestoran = "Restoran Jawa";
        String alamat = "Jl. Raya No. 123, Yogyakarta";
        String menuMakanan = "Nasi Goreng Jawa, Sate Ayam, Gudeg";
        double hargaMakanan = 25000.0;
        boolean bukaSetiapHari = true;
        char jenisMakanan = 'B';

        System.out.println("Nama Restoran: " + namaRestoran);
        System.out.println("Alamat: " + alamat);
        System.out.println("Menu Makanan: " + menuMakanan);
        System.out.println("Harga Makanan: Rp " + hargaMakanan);
        System.out.println("Buka Setiap Hari: " + (bukaSetiapHari ? "Ya" : "Tidak"));
        System.out.println("Jenis Makanan: " + jenisMakanan);

        if (bukaSetiapHari) {
            System.out.println("Restoran ini buka setiap hari.");
        } else {
            System.out.println("Restoran ini tidak buka setiap hari.");
        }
    }
}
