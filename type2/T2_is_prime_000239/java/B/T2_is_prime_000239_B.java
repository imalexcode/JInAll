public class T2_is_prime_000239_B {
    public static boolean ehPrimo2(int n_ChUUDc) {
        if (n_ChUUDc <= 1) return false;
        for (int i = 2; i * i <= n_ChUUDc; i++) {
            if (n_ChUUDc % i == 0) return false;
        }
        return true;
    }
}
