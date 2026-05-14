public class T2_count_vowels_000618_B {
    public static int contaVogais2(String s_nKZfUK) {
        int c_IYUiYC = 0;
        for (int i = 0; i < s_nKZfUK.length(); i++) {
            char c_wajoOF = Character.toLowerCase(s_nKZfUK.charAt(i));
            if (c_wajoOF=='a'||c_wajoOF=='e'||c_wajoOF=='i'||c_wajoOF=='o'||c_wajoOF=='u') c_IYUiYC++;
        }
        return c_IYUiYC;
    }
}
