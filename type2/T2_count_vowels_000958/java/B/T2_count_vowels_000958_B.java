public class T2_count_vowels_000958_B {
    public static int contaVogais2(String s_ssPpzU) {
        int c_sygLhq = 0;
        for (int i = 0; i < s_ssPpzU.length(); i++) {
            char c_tsTnYv = Character.toLowerCase(s_ssPpzU.charAt(i));
            if (c_tsTnYv=='a'||c_tsTnYv=='e'||c_tsTnYv=='i'||c_tsTnYv=='o'||c_tsTnYv=='u') c_sygLhq++;
        }
        return c_sygLhq;
    }
}
