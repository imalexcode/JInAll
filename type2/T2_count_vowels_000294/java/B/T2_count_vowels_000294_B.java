public class T2_count_vowels_000294_B {
    public static int contaVogais2(String s_hLspHw) {
        int c_EVFaaS = 0;
        for (int i = 0; i < s_hLspHw.length(); i++) {
            char c_FiGXck = Character.toLowerCase(s_hLspHw.charAt(i));
            if (c_FiGXck=='a'||c_FiGXck=='e'||c_FiGXck=='i'||c_FiGXck=='o'||c_FiGXck=='u') c_EVFaaS++;
        }
        return c_EVFaaS;
    }
}
