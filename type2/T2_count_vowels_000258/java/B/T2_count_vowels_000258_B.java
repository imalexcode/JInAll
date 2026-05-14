public class T2_count_vowels_000258_B {
    public static int contaVogais2(String s_fLzxpS) {
        int c_XCEWWP = 0;
        for (int i = 0; i < s_fLzxpS.length(); i++) {
            char c_xwenRt = Character.toLowerCase(s_fLzxpS.charAt(i));
            if (c_xwenRt=='a'||c_xwenRt=='e'||c_xwenRt=='i'||c_xwenRt=='o'||c_xwenRt=='u') c_XCEWWP++;
        }
        return c_XCEWWP;
    }
}
