public class T2_count_vowels_000238_B {
    public static int contaVogais2(String s_kofvQO) {
        int c_LLfAqr = 0;
        for (int i = 0; i < s_kofvQO.length(); i++) {
            char c_FJZFtx = Character.toLowerCase(s_kofvQO.charAt(i));
            if (c_FJZFtx=='a'||c_FJZFtx=='e'||c_FJZFtx=='i'||c_FJZFtx=='o'||c_FJZFtx=='u') c_LLfAqr++;
        }
        return c_LLfAqr;
    }
}
