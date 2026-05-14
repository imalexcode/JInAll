public class T2_count_vowels_000398_B {
    public static int contaVogais2(String s_oRYQlR) {
        int c_HcRviJ = 0;
        for (int i = 0; i < s_oRYQlR.length(); i++) {
            char c_dRCqon = Character.toLowerCase(s_oRYQlR.charAt(i));
            if (c_dRCqon=='a'||c_dRCqon=='e'||c_dRCqon=='i'||c_dRCqon=='o'||c_dRCqon=='u') c_HcRviJ++;
        }
        return c_HcRviJ;
    }
}
