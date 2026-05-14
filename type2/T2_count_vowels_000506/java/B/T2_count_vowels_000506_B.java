public class T2_count_vowels_000506_B {
    public static int contaVogais2(String s_XzpPtb) {
        int c_JEihEv = 0;
        for (int i = 0; i < s_XzpPtb.length(); i++) {
            char c_cHnFxA = Character.toLowerCase(s_XzpPtb.charAt(i));
            if (c_cHnFxA=='a'||c_cHnFxA=='e'||c_cHnFxA=='i'||c_cHnFxA=='o'||c_cHnFxA=='u') c_JEihEv++;
        }
        return c_JEihEv;
    }
}
