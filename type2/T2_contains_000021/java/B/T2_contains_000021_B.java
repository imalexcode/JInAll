public class T2_contains_000021_B {
    public static boolean contemElemento(int[] v_VrpTYC, int a_CtngsQ) {
        for (int i = 0; i < v_VrpTYC.length; i++) {
            if (v_VrpTYC[i] == a_CtngsQ) return true;
        }
        return false;
    }
}
