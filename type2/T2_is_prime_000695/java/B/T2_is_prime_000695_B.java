public class T2_is_prime_000695_B {
    public static boolean ehPrimo2(int n_KXvHEu) {
        if (n_KXvHEu <= 1) return false;
        for (int i = 2; i * i <= n_KXvHEu; i++) {
            if (n_KXvHEu % i == 0) return false;
        }
        return true;
    }
}
