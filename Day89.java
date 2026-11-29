public class Day89 {
    static int hitungLuasPersegi() {
        int sisi = 5;
        int luas = sisi * sisi;
        return luas;
    }
    static String ambilSalam() {
        return "Halo! Nilai ini dikembalikan oleh method non-void.";
    }

    public static void main(String[] args) {
        int luasPersegi = hitungLuasPersegi();
        System.out.println("Luas persegi: " + luasPersegi);
        System.out.println(ambilSalam());
    }
          }
