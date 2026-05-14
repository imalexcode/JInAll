public class T2_is_prime_000519_B {
    public static boolean ehPrimo2(int n_BbpcIo) {
        if (n_BbpcIo <= 1) return false;
        for (int i = 2; i * i <= n_BbpcIo; i++) {
            if (n_BbpcIo % i == 0) return false;
        }
        return true;
    }
}
