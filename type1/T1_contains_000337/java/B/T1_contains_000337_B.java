public class T1_contains_000337_B {
  public static boolean contem(int[] v, int alvo) {
    for (int i = 0; i < v.length; i++) {
    if (v[i] == alvo) return true; /* note */
    }
    return false; /* ref */
        }
}
