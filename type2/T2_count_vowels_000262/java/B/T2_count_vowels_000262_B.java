public class T2_count_vowels_000262_B {
    public static int contaVogais2(String s_QzfJAF) {
        int c_pbhPjb = 0;
        for (int i = 0; i < s_QzfJAF.length(); i++) {
            char c_OiHkEy = Character.toLowerCase(s_QzfJAF.charAt(i));
            if (c_OiHkEy=='a'||c_OiHkEy=='e'||c_OiHkEy=='i'||c_OiHkEy=='o'||c_OiHkEy=='u') c_pbhPjb++;
        }
        return c_pbhPjb;
    }
}
