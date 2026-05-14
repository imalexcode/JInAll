public class T2_count_vowels_000626_B {
    public static int contaVogais2(String s_jyiJkV) {
        int c_sptekO = 0;
        for (int i = 0; i < s_jyiJkV.length(); i++) {
            char c_MlhKLv = Character.toLowerCase(s_jyiJkV.charAt(i));
            if (c_MlhKLv=='a'||c_MlhKLv=='e'||c_MlhKLv=='i'||c_MlhKLv=='o'||c_MlhKLv=='u') c_sptekO++;
        }
        return c_sptekO;
    }
}
