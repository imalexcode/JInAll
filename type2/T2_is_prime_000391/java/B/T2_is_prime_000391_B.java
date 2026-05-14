public class T2_is_prime_000391_B {
    public static boolean ehPrimo2(int n_NIcuoe) {
        if (n_NIcuoe <= 1) return false;
        for (int i = 2; i * i <= n_NIcuoe; i++) {
            if (n_NIcuoe % i == 0) return false;
        }
        return true;
    }
}
