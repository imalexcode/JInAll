public class T2_is_prime_000839_B {
    public static boolean ehPrimo2(int n_qvVoof) {
        if (n_qvVoof <= 1) return false;
        for (int i = 2; i * i <= n_qvVoof; i++) {
            if (n_qvVoof % i == 0) return false;
        }
        return true;
    }
}
