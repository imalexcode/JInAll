public class T2_is_prime_000467_B {
    public static boolean ehPrimo2(int n_cvsgph) {
        if (n_cvsgph <= 1) return false;
        for (int i = 2; i * i <= n_cvsgph; i++) {
            if (n_cvsgph % i == 0) return false;
        }
        return true;
    }
}
