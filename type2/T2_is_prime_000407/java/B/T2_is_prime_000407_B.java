public class T2_is_prime_000407_B {
    public static boolean ehPrimo2(int n_fabPfu) {
        if (n_fabPfu <= 1) return false;
        for (int i = 2; i * i <= n_fabPfu; i++) {
            if (n_fabPfu % i == 0) return false;
        }
        return true;
    }
}
