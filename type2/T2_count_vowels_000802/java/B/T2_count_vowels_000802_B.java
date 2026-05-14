public class T2_count_vowels_000802_B {
    public static int contaVogais2(String s_XcRuuS) {
        int c_JUOYuZ = 0;
        for (int i = 0; i < s_XcRuuS.length(); i++) {
            char c_BdxzPf = Character.toLowerCase(s_XcRuuS.charAt(i));
            if (c_BdxzPf=='a'||c_BdxzPf=='e'||c_BdxzPf=='i'||c_BdxzPf=='o'||c_BdxzPf=='u') c_JUOYuZ++;
        }
        return c_JUOYuZ;
    }
}
