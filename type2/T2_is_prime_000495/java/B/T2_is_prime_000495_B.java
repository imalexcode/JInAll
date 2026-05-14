public class T2_is_prime_000495_B {
    public static boolean ehPrimo2(int n_IQBBgX) {
        if (n_IQBBgX <= 1) return false;
        for (int i = 2; i * i <= n_IQBBgX; i++) {
            if (n_IQBBgX % i == 0) return false;
        }
        return true;
    }
}
