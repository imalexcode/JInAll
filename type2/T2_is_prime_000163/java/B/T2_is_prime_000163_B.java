public class T2_is_prime_000163_B {
    public static boolean ehPrimo2(int n_NxwZLx) {
        if (n_NxwZLx <= 1) return false;
        for (int i = 2; i * i <= n_NxwZLx; i++) {
            if (n_NxwZLx % i == 0) return false;
        }
        return true;
    }
}
