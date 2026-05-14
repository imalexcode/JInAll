public class T2_count_vowels_000910_B {
    public static int contaVogais2(String s_afXdLR) {
        int c_StzDsL = 0;
        for (int i = 0; i < s_afXdLR.length(); i++) {
            char c_PhunXG = Character.toLowerCase(s_afXdLR.charAt(i));
            if (c_PhunXG=='a'||c_PhunXG=='e'||c_PhunXG=='i'||c_PhunXG=='o'||c_PhunXG=='u') c_StzDsL++;
        }
        return c_StzDsL;
    }
}
