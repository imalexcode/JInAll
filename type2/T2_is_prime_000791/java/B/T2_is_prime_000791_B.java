public class T2_is_prime_000791_B {
    public static boolean ehPrimo2(int n_RnbCei) {
        if (n_RnbCei <= 1) return false;
        for (int i = 2; i * i <= n_RnbCei; i++) {
            if (n_RnbCei % i == 0) return false;
        }
        return true;
    }
}
