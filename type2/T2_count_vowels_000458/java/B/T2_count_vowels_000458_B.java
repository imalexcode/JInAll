public class T2_count_vowels_000458_B {
    public static int contaVogais2(String s_oKXrxT) {
        int c_lIlmFo = 0;
        for (int i = 0; i < s_oKXrxT.length(); i++) {
            char c_eCgnTf = Character.toLowerCase(s_oKXrxT.charAt(i));
            if (c_eCgnTf=='a'||c_eCgnTf=='e'||c_eCgnTf=='i'||c_eCgnTf=='o'||c_eCgnTf=='u') c_lIlmFo++;
        }
        return c_lIlmFo;
    }
}
