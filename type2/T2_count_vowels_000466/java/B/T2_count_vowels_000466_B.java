public class T2_count_vowels_000466_B {
    public static int contaVogais2(String s_KNLKUe) {
        int c_Ctudly = 0;
        for (int i = 0; i < s_KNLKUe.length(); i++) {
            char c_jXTzrJ = Character.toLowerCase(s_KNLKUe.charAt(i));
            if (c_jXTzrJ=='a'||c_jXTzrJ=='e'||c_jXTzrJ=='i'||c_jXTzrJ=='o'||c_jXTzrJ=='u') c_Ctudly++;
        }
        return c_Ctudly;
    }
}
