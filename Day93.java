public class Day93{

    static void cetakStrukPembuka() {
        System.out.println("==============================");
        System.out.println("      STRUK PEMBELIAN         ");
        System.out.println("==============================");
    }

    static void cetakCatatanKaki() {
        System.out.println("------------------------------");
        System.out.println("Terima kasih telah berbelanja.");
    }

    public static void main(String[] args) {
        cetakStrukPembuka();
        System.out.println("Item: Buku Java Dasar");
        System.out.println("Harga: Rp75.000");
        cetakCatatanKaki();
    }
}
