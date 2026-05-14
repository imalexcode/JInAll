public class T2_count_vowels_000386_B {
    public static int contaVogais2(String s_rVxcrk) {
        int c_rplaxt = 0;
        for (int i = 0; i < s_rVxcrk.length(); i++) {
            char c_sSZiev = Character.toLowerCase(s_rVxcrk.charAt(i));
            if (c_sSZiev=='a'||c_sSZiev=='e'||c_sSZiev=='i'||c_sSZiev=='o'||c_sSZiev=='u') c_rplaxt++;
        }
        return c_rplaxt;
    }
}
