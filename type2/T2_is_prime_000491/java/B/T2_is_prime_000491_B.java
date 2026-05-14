public class T2_is_prime_000491_B {
    public static boolean ehPrimo2(int n_swTNvR) {
        if (n_swTNvR <= 1) return false;
        for (int i = 2; i * i <= n_swTNvR; i++) {
            if (n_swTNvR % i == 0) return false;
        }
        return true;
    }
}
