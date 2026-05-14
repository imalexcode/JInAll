public class T2_is_prime_000927_B {
    public static boolean ehPrimo2(int n_Xfnloy) {
        if (n_Xfnloy <= 1) return false;
        for (int i = 2; i * i <= n_Xfnloy; i++) {
            if (n_Xfnloy % i == 0) return false;
        }
        return true;
    }
}
