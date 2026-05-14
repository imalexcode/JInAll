public class T2_is_prime_000147_B {
    public static boolean ehPrimo2(int n_RQdpLk) {
        if (n_RQdpLk <= 1) return false;
        for (int i = 2; i * i <= n_RQdpLk; i++) {
            if (n_RQdpLk % i == 0) return false;
        }
        return true;
    }
}
