public class T2_is_prime_000531_B {
    public static boolean ehPrimo2(int n_aMPGzF) {
        if (n_aMPGzF <= 1) return false;
        for (int i = 2; i * i <= n_aMPGzF; i++) {
            if (n_aMPGzF % i == 0) return false;
        }
        return true;
    }
}
