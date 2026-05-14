public class T2_count_vowels_000082_B {
    public static int contaVogais2(String s_AXJwqa) {
        int c_UTxNPX = 0;
        for (int i = 0; i < s_AXJwqa.length(); i++) {
            char c_btjMIM = Character.toLowerCase(s_AXJwqa.charAt(i));
            if (c_btjMIM=='a'||c_btjMIM=='e'||c_btjMIM=='i'||c_btjMIM=='o'||c_btjMIM=='u') c_UTxNPX++;
        }
        return c_UTxNPX;
    }
}
