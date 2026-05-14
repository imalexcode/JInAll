public class T2_count_vowels_000638_B {
    public static int contaVogais2(String s_TwdQIc) {
        int c_pdOawr = 0;
        for (int i = 0; i < s_TwdQIc.length(); i++) {
            char c_lqZWpT = Character.toLowerCase(s_TwdQIc.charAt(i));
            if (c_lqZWpT=='a'||c_lqZWpT=='e'||c_lqZWpT=='i'||c_lqZWpT=='o'||c_lqZWpT=='u') c_pdOawr++;
        }
        return c_pdOawr;
    }
}
