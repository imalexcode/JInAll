public class T2_count_vowels_000306_B {
    public static int contaVogais2(String s_gIUwxN) {
        int c_dUdnAn = 0;
        for (int i = 0; i < s_gIUwxN.length(); i++) {
            char c_LlRLcn = Character.toLowerCase(s_gIUwxN.charAt(i));
            if (c_LlRLcn=='a'||c_LlRLcn=='e'||c_LlRLcn=='i'||c_LlRLcn=='o'||c_LlRLcn=='u') c_dUdnAn++;
        }
        return c_dUdnAn;
    }
}
