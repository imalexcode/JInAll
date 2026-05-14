public class T2_is_prime_000851_B {
    public static boolean ehPrimo2(int n_sjbyGn) {
        if (n_sjbyGn <= 1) return false;
        for (int i = 2; i * i <= n_sjbyGn; i++) {
            if (n_sjbyGn % i == 0) return false;
        }
        return true;
    }
}
