public class T2_is_prime_000699_B {
    public static boolean ehPrimo2(int n_Kdlwty) {
        if (n_Kdlwty <= 1) return false;
        for (int i = 2; i * i <= n_Kdlwty; i++) {
            if (n_Kdlwty % i == 0) return false;
        }
        return true;
    }
}
