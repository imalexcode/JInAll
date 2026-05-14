public class T2_count_vowels_000470_B {
    public static int contaVogais2(String s_RzYaef) {
        int c_LmTZot = 0;
        for (int i = 0; i < s_RzYaef.length(); i++) {
            char c_RSzCaa = Character.toLowerCase(s_RzYaef.charAt(i));
            if (c_RSzCaa=='a'||c_RSzCaa=='e'||c_RSzCaa=='i'||c_RSzCaa=='o'||c_RSzCaa=='u') c_LmTZot++;
        }
        return c_LmTZot;
    }
}
