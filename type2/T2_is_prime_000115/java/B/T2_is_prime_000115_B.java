public class T2_is_prime_000115_B {
    public static boolean ehPrimo(int n_kFFofr) {
        if (n_kFFofr <= 1) return false;
        for (int i = 2; i * i <= n_kFFofr; i++) {
            if (n_kFFofr % i == 0) return false;
        }
        return true;
    }
}
