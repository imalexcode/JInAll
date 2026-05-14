public class T2_count_vowels_000650_B {
    public static int contaVogais(String s_dWYscF) {
        int c_orTwIf = 0;
        for (int i = 0; i < s_dWYscF.length(); i++) {
            char c_tVIprN = Character.toLowerCase(s_dWYscF.charAt(i));
            if (c_tVIprN=='a'||c_tVIprN=='e'||c_tVIprN=='i'||c_tVIprN=='o'||c_tVIprN=='u') c_orTwIf++;
        }
        return c_orTwIf;
    }
}
