public class T2_count_vowels_000426_B {
    public static int contaVogais2(String s_kPQJDY) {
        int c_ZvtWwF = 0;
        for (int i = 0; i < s_kPQJDY.length(); i++) {
            char c_XxqZjq = Character.toLowerCase(s_kPQJDY.charAt(i));
            if (c_XxqZjq=='a'||c_XxqZjq=='e'||c_XxqZjq=='i'||c_XxqZjq=='o'||c_XxqZjq=='u') c_ZvtWwF++;
        }
        return c_ZvtWwF;
    }
}
