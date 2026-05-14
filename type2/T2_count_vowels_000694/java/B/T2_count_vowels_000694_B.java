public class T2_count_vowels_000694_B {
    public static int contaVogais2(String s_lVlTpG) {
        int c_UYyGBb = 0;
        for (int i = 0; i < s_lVlTpG.length(); i++) {
            char c_jLkqWX = Character.toLowerCase(s_lVlTpG.charAt(i));
            if (c_jLkqWX=='a'||c_jLkqWX=='e'||c_jLkqWX=='i'||c_jLkqWX=='o'||c_jLkqWX=='u') c_UYyGBb++;
        }
        return c_UYyGBb;
    }
}
