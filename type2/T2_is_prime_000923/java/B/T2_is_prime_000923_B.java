public class T2_is_prime_000923_B {
    public static boolean ehPrimo2(int n_kUrovs) {
        if (n_kUrovs <= 1) return false;
        for (int i = 2; i * i <= n_kUrovs; i++) {
            if (n_kUrovs % i == 0) return false;
        }
        return true;
    }
}
