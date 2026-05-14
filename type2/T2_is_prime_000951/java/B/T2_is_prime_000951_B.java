public class T2_is_prime_000951_B {
    public static boolean ehPrimo2(int n_BvAGvs) {
        if (n_BvAGvs <= 1) return false;
        for (int i = 2; i * i <= n_BvAGvs; i++) {
            if (n_BvAGvs % i == 0) return false;
        }
        return true;
    }
}
