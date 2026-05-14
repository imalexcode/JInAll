public class T2_is_prime_000767_B {
    public static boolean ehPrimo2(int n_koFcuG) {
        if (n_koFcuG <= 1) return false;
        for (int i = 2; i * i <= n_koFcuG; i++) {
            if (n_koFcuG % i == 0) return false;
        }
        return true;
    }
}
