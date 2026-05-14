public class T2_count_vowels_000778_B {
    public static int contaVogais2(String s_sRuyhT) {
        int c_oQHUPP = 0;
        for (int i = 0; i < s_sRuyhT.length(); i++) {
            char c_LtLQgI = Character.toLowerCase(s_sRuyhT.charAt(i));
            if (c_LtLQgI=='a'||c_LtLQgI=='e'||c_LtLQgI=='i'||c_LtLQgI=='o'||c_LtLQgI=='u') c_oQHUPP++;
        }
        return c_oQHUPP;
    }
}
