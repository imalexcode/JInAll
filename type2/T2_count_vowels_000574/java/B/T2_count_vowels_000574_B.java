public class T2_count_vowels_000574_B {
    public static int contaVogais2(String s_qolfhy) {
        int c_HQlKTl = 0;
        for (int i = 0; i < s_qolfhy.length(); i++) {
            char c_YdJAfs = Character.toLowerCase(s_qolfhy.charAt(i));
            if (c_YdJAfs=='a'||c_YdJAfs=='e'||c_YdJAfs=='i'||c_YdJAfs=='o'||c_YdJAfs=='u') c_HQlKTl++;
        }
        return c_HQlKTl;
    }
}
