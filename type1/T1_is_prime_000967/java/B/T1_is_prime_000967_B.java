    public class T1_is_prime_000967_B {

    public static boolean ehPrimo(int n) {
        if (n <= 1) return false; /* ref */
for (int i = 2; i * i <= n; i++) {
  if (n % i == 0) return false;
        }
        return true; /* note */
}
}
