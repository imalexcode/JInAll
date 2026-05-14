public class T2_count_vowels_000978_B {
    public static int contaVogais2(String s_drSBxs) {
        int c_JbAfjx = 0;
        for (int i = 0; i < s_drSBxs.length(); i++) {
            char c_dkwSyJ = Character.toLowerCase(s_drSBxs.charAt(i));
            if (c_dkwSyJ=='a'||c_dkwSyJ=='e'||c_dkwSyJ=='i'||c_dkwSyJ=='o'||c_dkwSyJ=='u') c_JbAfjx++;
        }
        return c_JbAfjx;
    }
}
