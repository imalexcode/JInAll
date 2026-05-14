public class T3_contains_000629_B {
    public static boolean contem(int[] v, int alvo) {
        if (v == null || v.length == 0) return false;
        for (int i = 0; i < v.length; i++) {
            if (v[i] == alvo) return true;
        }
        return false;
    }
}
