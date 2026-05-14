public class T2_is_prime_000423_B {
    public static boolean ehPrimo2(int n_FdhRyE) {
        if (n_FdhRyE <= 1) return false;
        for (int i = 2; i * i <= n_FdhRyE; i++) {
            if (n_FdhRyE % i == 0) return false;
        }
        return true;
    }
}
