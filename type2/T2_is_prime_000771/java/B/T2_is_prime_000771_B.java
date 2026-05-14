public class T2_is_prime_000771_B {
    public static boolean ehPrimo2(int n_YKBRyu) {
        if (n_YKBRyu <= 1) return false;
        for (int i = 2; i * i <= n_YKBRyu; i++) {
            if (n_YKBRyu % i == 0) return false;
        }
        return true;
    }
}
