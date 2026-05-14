public class T2_is_prime_000643_B {
    public static boolean ehPrimo(int n_KyyonF) {
        if (n_KyyonF <= 1) return false;
        for (int i = 2; i * i <= n_KyyonF; i++) {
            if (n_KyyonF % i == 0) return false;
        }
        return true;
    }
}
