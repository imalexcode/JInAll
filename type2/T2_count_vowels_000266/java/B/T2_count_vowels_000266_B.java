public class T2_count_vowels_000266_B {
    public static int contaVogais2(String s_BvkEXB) {
        int c_JjQeue = 0;
        for (int i = 0; i < s_BvkEXB.length(); i++) {
            char c_TPbBdP = Character.toLowerCase(s_BvkEXB.charAt(i));
            if (c_TPbBdP=='a'||c_TPbBdP=='e'||c_TPbBdP=='i'||c_TPbBdP=='o'||c_TPbBdP=='u') c_JjQeue++;
        }
        return c_JjQeue;
    }
}
