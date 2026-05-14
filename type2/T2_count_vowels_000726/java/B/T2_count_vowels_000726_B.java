public class T2_count_vowels_000726_B {
    public static int contaVogais2(String s_BYJFOY) {
        int c_ROCmAp = 0;
        for (int i = 0; i < s_BYJFOY.length(); i++) {
            char c_aexSLG = Character.toLowerCase(s_BYJFOY.charAt(i));
            if (c_aexSLG=='a'||c_aexSLG=='e'||c_aexSLG=='i'||c_aexSLG=='o'||c_aexSLG=='u') c_ROCmAp++;
        }
        return c_ROCmAp;
    }
}
