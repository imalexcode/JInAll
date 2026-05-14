public class T2_count_vowels_000570_B {
    public static int contaVogais2(String s_tzlfvm) {
        int c_nLWwTB = 0;
        for (int i = 0; i < s_tzlfvm.length(); i++) {
            char c_OovbfB = Character.toLowerCase(s_tzlfvm.charAt(i));
            if (c_OovbfB=='a'||c_OovbfB=='e'||c_OovbfB=='i'||c_OovbfB=='o'||c_OovbfB=='u') c_nLWwTB++;
        }
        return c_nLWwTB;
    }
}
