public class T2_count_vowels_000874_B {
    public static int contaVogais2(String s_EbJWrO) {
        int c_luvmuV = 0;
        for (int i = 0; i < s_EbJWrO.length(); i++) {
            char c_GiEajR = Character.toLowerCase(s_EbJWrO.charAt(i));
            if (c_GiEajR=='a'||c_GiEajR=='e'||c_GiEajR=='i'||c_GiEajR=='o'||c_GiEajR=='u') c_luvmuV++;
        }
        return c_luvmuV;
    }
}
