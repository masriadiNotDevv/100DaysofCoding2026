public class Day97 {

    static void hitungMundur(int n) {
        if (n <= 0) {
            System.out.println("Selesai!");
            return;
        }

        System.out.println("Angka: " + n);
        hitungMundur(n - 1);
    }

    public static void main(String[] args) {
        hitungMundur(3);
    }
}
