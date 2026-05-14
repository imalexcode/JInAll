public class T2_is_prime_000947_B {
    public static boolean ehPrimo2(int n_aMklPM) {
        if (n_aMklPM <= 1) return false;
        for (int i = 2; i * i <= n_aMklPM; i++) {
            if (n_aMklPM % i == 0) return false;
        }
        return true;
    }
}
