public class T2_count_vowels_000534_B {
    public static int contaVogais2(String s_DpEaBz) {
        int c_Zlotoa = 0;
        for (int i = 0; i < s_DpEaBz.length(); i++) {
            char c_jjGOMY = Character.toLowerCase(s_DpEaBz.charAt(i));
            if (c_jjGOMY=='a'||c_jjGOMY=='e'||c_jjGOMY=='i'||c_jjGOMY=='o'||c_jjGOMY=='u') c_Zlotoa++;
        }
        return c_Zlotoa;
    }
}
