public class T2_count_vowels_000858_B {
    public static int contaVogais2(String s_mhovYP) {
        int c_ErTMgk = 0;
        for (int i = 0; i < s_mhovYP.length(); i++) {
            char c_rijNOX = Character.toLowerCase(s_mhovYP.charAt(i));
            if (c_rijNOX=='a'||c_rijNOX=='e'||c_rijNOX=='i'||c_rijNOX=='o'||c_rijNOX=='u') c_ErTMgk++;
        }
        return c_ErTMgk;
    }
}
