public class T2_is_prime_000327_B {
    public static boolean ehPrimo2(int n_UGmKyE) {
        if (n_UGmKyE <= 1) return false;
        for (int i = 2; i * i <= n_UGmKyE; i++) {
            if (n_UGmKyE % i == 0) return false;
        }
        return true;
    }
}
