public class T2_is_prime_000535_B {
    public static boolean ehPrimo(int n_vNsdvz) {
        if (n_vNsdvz <= 1) return false;
        for (int i = 2; i * i <= n_vNsdvz; i++) {
            if (n_vNsdvz % i == 0) return false;
        }
        return true;
    }
}
