public class T2_is_prime_000271_B {
    public static boolean ehPrimo2(int n_JgMmlJ) {
        if (n_JgMmlJ <= 1) return false;
        for (int i = 2; i * i <= n_JgMmlJ; i++) {
            if (n_JgMmlJ % i == 0) return false;
        }
        return true;
    }
}
