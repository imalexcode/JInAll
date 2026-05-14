public class T2_count_vowels_000234_B {
    public static int contaVogais2(String s_YDqgAe) {
        int c_FPecIN = 0;
        for (int i = 0; i < s_YDqgAe.length(); i++) {
            char c_uIQQPt = Character.toLowerCase(s_YDqgAe.charAt(i));
            if (c_uIQQPt=='a'||c_uIQQPt=='e'||c_uIQQPt=='i'||c_uIQQPt=='o'||c_uIQQPt=='u') c_FPecIN++;
        }
        return c_FPecIN;
    }
}
