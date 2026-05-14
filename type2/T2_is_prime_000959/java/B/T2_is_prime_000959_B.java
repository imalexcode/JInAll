public class T2_is_prime_000959_B {
    public static boolean ehPrimo2(int n_uyyfyJ) {
        if (n_uyyfyJ <= 1) return false;
        for (int i = 2; i * i <= n_uyyfyJ; i++) {
            if (n_uyyfyJ % i == 0) return false;
        }
        return true;
    }
}
