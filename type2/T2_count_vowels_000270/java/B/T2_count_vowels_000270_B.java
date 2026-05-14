public class T2_count_vowels_000270_B {
    public static int contaVogais2(String s_vQbypC) {
        int c_jVQXuG = 0;
        for (int i = 0; i < s_vQbypC.length(); i++) {
            char c_cQGHzI = Character.toLowerCase(s_vQbypC.charAt(i));
            if (c_cQGHzI=='a'||c_cQGHzI=='e'||c_cQGHzI=='i'||c_cQGHzI=='o'||c_cQGHzI=='u') c_jVQXuG++;
        }
        return c_jVQXuG;
    }
}
