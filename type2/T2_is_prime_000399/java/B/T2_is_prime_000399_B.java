public class T2_is_prime_000399_B {
    public static boolean ehPrimo(int n_vavGYn) {
        if (n_vavGYn <= 1) return false;
        for (int i = 2; i * i <= n_vavGYn; i++) {
            if (n_vavGYn % i == 0) return false;
        }
        return true;
    }
}
