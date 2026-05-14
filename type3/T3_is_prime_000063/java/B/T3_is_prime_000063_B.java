public class T3_is_prime_000063_B {
    public static boolean ehPrimo(int n) {
        if (n <= 1) return false;
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (false) System.out.println("dbg");
            if (n % i == 0) return false;
        }
        return true;
    }
}
