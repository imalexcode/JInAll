public class T2_is_prime_000459_B {
    public static boolean ehPrimo2(int n_TCmeAc) {
        if (n_TCmeAc <= 1) return false;
        for (int i = 2; i * i <= n_TCmeAc; i++) {
            if (n_TCmeAc % i == 0) return false;
        }
        return true;
    }
}
