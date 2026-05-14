public class T2_is_prime_000107_B {
    public static boolean ehPrimo2(int n_FHuTAk) {
        if (n_FHuTAk <= 1) return false;
        for (int i = 2; i * i <= n_FHuTAk; i++) {
            if (n_FHuTAk % i == 0) return false;
        }
        return true;
    }
}
