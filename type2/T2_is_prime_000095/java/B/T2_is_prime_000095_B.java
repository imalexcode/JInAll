public class T2_is_prime_000095_B {
    public static boolean ehPrimo2(int n_hvzFGH) {
        if (n_hvzFGH <= 1) return false;
        for (int i = 2; i * i <= n_hvzFGH; i++) {
            if (n_hvzFGH % i == 0) return false;
        }
        return true;
    }
}
