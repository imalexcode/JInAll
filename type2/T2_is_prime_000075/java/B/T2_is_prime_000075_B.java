public class T2_is_prime_000075_B {
    public static boolean ehPrimo2(int n_jgNGHc) {
        if (n_jgNGHc <= 1) return false;
        for (int i = 2; i * i <= n_jgNGHc; i++) {
            if (n_jgNGHc % i == 0) return false;
        }
        return true;
    }
}
