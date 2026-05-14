public class T2_is_prime_000279_B {
    public static boolean ehPrimo2(int n_eFMqSu) {
        if (n_eFMqSu <= 1) return false;
        for (int i = 2; i * i <= n_eFMqSu; i++) {
            if (n_eFMqSu % i == 0) return false;
        }
        return true;
    }
}
