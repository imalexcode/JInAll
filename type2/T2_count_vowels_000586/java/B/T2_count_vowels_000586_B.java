public class T2_count_vowels_000586_B {
    public static int contaVogais2(String s_LDcmGw) {
        int c_wDtOhR = 0;
        for (int i = 0; i < s_LDcmGw.length(); i++) {
            char c_vTdsRG = Character.toLowerCase(s_LDcmGw.charAt(i));
            if (c_vTdsRG=='a'||c_vTdsRG=='e'||c_vTdsRG=='i'||c_vTdsRG=='o'||c_vTdsRG=='u') c_wDtOhR++;
        }
        return c_wDtOhR;
    }
}
