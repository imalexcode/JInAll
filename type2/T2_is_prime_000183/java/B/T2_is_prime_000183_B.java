public class T2_is_prime_000183_B {
    public static boolean ehPrimo2(int n_kSpLeC) {
        if (n_kSpLeC <= 1) return false;
        for (int i = 2; i * i <= n_kSpLeC; i++) {
            if (n_kSpLeC % i == 0) return false;
        }
        return true;
    }
}
