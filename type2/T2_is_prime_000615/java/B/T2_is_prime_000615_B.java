public class T2_is_prime_000615_B {
    public static boolean ehPrimo2(int n_eKkqQP) {
        if (n_eKkqQP <= 1) return false;
        for (int i = 2; i * i <= n_eKkqQP; i++) {
            if (n_eKkqQP % i == 0) return false;
        }
        return true;
    }
}
