public class T2_count_vowels_000710_B {
    public static int contaVogais2(String s_RGmrhA) {
        int c_ngLTgs = 0;
        for (int i = 0; i < s_RGmrhA.length(); i++) {
            char c_CAvLPy = Character.toLowerCase(s_RGmrhA.charAt(i));
            if (c_CAvLPy=='a'||c_CAvLPy=='e'||c_CAvLPy=='i'||c_CAvLPy=='o'||c_CAvLPy=='u') c_ngLTgs++;
        }
        return c_ngLTgs;
    }
}
