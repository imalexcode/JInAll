public class T2_is_prime_000759_B {
    public static boolean ehPrimo2(int n_OXYmnQ) {
        if (n_OXYmnQ <= 1) return false;
        for (int i = 2; i * i <= n_OXYmnQ; i++) {
            if (n_OXYmnQ % i == 0) return false;
        }
        return true;
    }
}
