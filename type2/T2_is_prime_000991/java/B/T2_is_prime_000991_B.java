public class T2_is_prime_000991_B {
    public static boolean ehPrimo2(int n_XJFQJC) {
        if (n_XJFQJC <= 1) return false;
        for (int i = 2; i * i <= n_XJFQJC; i++) {
            if (n_XJFQJC % i == 0) return false;
        }
        return true;
    }
}
