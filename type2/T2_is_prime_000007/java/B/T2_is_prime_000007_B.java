public class T2_is_prime_000007_B {
    public static boolean ehPrimo2(int n_gtvOlD) {
        if (n_gtvOlD <= 1) return false;
        for (int i = 2; i * i <= n_gtvOlD; i++) {
            if (n_gtvOlD % i == 0) return false;
        }
        return true;
    }
}
