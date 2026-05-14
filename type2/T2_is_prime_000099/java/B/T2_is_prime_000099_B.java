public class T2_is_prime_000099_B {
    public static boolean ehPrimo(int n_PDdMjV) {
        if (n_PDdMjV <= 1) return false;
        for (int i = 2; i * i <= n_PDdMjV; i++) {
            if (n_PDdMjV % i == 0) return false;
        }
        return true;
    }
}
