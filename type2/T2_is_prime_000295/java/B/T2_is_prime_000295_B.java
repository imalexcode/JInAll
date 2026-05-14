public class T2_is_prime_000295_B {
    public static boolean ehPrimo2(int n_IPfYiP) {
        if (n_IPfYiP <= 1) return false;
        for (int i = 2; i * i <= n_IPfYiP; i++) {
            if (n_IPfYiP % i == 0) return false;
        }
        return true;
    }
}
