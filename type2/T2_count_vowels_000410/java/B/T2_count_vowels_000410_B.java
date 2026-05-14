public class T2_count_vowels_000410_B {
    public static int contaVogais2(String s_sxZCxm) {
        int c_KMOJEz = 0;
        for (int i = 0; i < s_sxZCxm.length(); i++) {
            char c_TNgVqv = Character.toLowerCase(s_sxZCxm.charAt(i));
            if (c_TNgVqv=='a'||c_TNgVqv=='e'||c_TNgVqv=='i'||c_TNgVqv=='o'||c_TNgVqv=='u') c_KMOJEz++;
        }
        return c_KMOJEz;
    }
}
