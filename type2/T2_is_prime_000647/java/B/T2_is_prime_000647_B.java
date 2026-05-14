public class T2_is_prime_000647_B {
    public static boolean ehPrimo2(int n_UZulnk) {
        if (n_UZulnk <= 1) return false;
        for (int i = 2; i * i <= n_UZulnk; i++) {
            if (n_UZulnk % i == 0) return false;
        }
        return true;
    }
}
