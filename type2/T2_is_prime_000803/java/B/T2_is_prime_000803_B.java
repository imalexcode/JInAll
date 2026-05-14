public class T2_is_prime_000803_B {
    public static boolean ehPrimo2(int n_uWvmBx) {
        if (n_uWvmBx <= 1) return false;
        for (int i = 2; i * i <= n_uWvmBx; i++) {
            if (n_uWvmBx % i == 0) return false;
        }
        return true;
    }
}
