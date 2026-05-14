public class T2_is_prime_000583_B {
    public static boolean ehPrimo(int n_INznBv) {
        if (n_INznBv <= 1) return false;
        for (int i = 2; i * i <= n_INznBv; i++) {
            if (n_INznBv % i == 0) return false;
        }
        return true;
    }
}
