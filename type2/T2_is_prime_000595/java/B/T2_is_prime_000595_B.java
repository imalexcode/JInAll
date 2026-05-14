public class T2_is_prime_000595_B {
    public static boolean ehPrimo2(int n_UWcrTm) {
        if (n_UWcrTm <= 1) return false;
        for (int i = 2; i * i <= n_UWcrTm; i++) {
            if (n_UWcrTm % i == 0) return false;
        }
        return true;
    }
}
