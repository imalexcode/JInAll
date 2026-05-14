public class T2_count_vowels_000542_B {
    public static int contaVogais2(String s_QKBHkY) {
        int c_RqCsAF = 0;
        for (int i = 0; i < s_QKBHkY.length(); i++) {
            char c_ywmCep = Character.toLowerCase(s_QKBHkY.charAt(i));
            if (c_ywmCep=='a'||c_ywmCep=='e'||c_ywmCep=='i'||c_ywmCep=='o'||c_ywmCep=='u') c_RqCsAF++;
        }
        return c_RqCsAF;
    }
}
