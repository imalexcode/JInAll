public class T2_count_vowels_000254_B {
    public static int contaVogais2(String s_iBAaQw) {
        int c_GBkgzy = 0;
        for (int i = 0; i < s_iBAaQw.length(); i++) {
            char c_qxoZGT = Character.toLowerCase(s_iBAaQw.charAt(i));
            if (c_qxoZGT=='a'||c_qxoZGT=='e'||c_qxoZGT=='i'||c_qxoZGT=='o'||c_qxoZGT=='u') c_GBkgzy++;
        }
        return c_GBkgzy;
    }
}
