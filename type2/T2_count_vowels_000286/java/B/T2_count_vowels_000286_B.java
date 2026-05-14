public class T2_count_vowels_000286_B {
    public static int contaVogais2(String s_bnOdcE) {
        int c_zJDGTH = 0;
        for (int i = 0; i < s_bnOdcE.length(); i++) {
            char c_mWdYUs = Character.toLowerCase(s_bnOdcE.charAt(i));
            if (c_mWdYUs=='a'||c_mWdYUs=='e'||c_mWdYUs=='i'||c_mWdYUs=='o'||c_mWdYUs=='u') c_zJDGTH++;
        }
        return c_zJDGTH;
    }
}
