public class Day98 {

    static int fibonacci(int n) {
      
        if (n <= 1) {
            return n;
        }
        
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int n = 7;

        System.out.println("Deretan Fibonacci dari 1 sampai " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i));
            if (i < n) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
