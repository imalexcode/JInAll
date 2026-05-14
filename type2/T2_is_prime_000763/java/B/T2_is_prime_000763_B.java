public class T2_is_prime_000763_B {
    public static boolean ehPrimo(int n_mvGIsy) {
        if (n_mvGIsy <= 1) return false;
        for (int i = 2; i * i <= n_mvGIsy; i++) {
            if (n_mvGIsy % i == 0) return false;
        }
        return true;
    }
}
