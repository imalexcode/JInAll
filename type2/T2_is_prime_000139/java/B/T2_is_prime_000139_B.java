public class T2_is_prime_000139_B {
    public static boolean ehPrimo2(int n_bIrMBC) {
        if (n_bIrMBC <= 1) return false;
        for (int i = 2; i * i <= n_bIrMBC; i++) {
            if (n_bIrMBC % i == 0) return false;
        }
        return true;
    }
}
