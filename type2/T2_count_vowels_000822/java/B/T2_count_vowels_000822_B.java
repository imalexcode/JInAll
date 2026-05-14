public class T2_count_vowels_000822_B {
    public static int contaVogais2(String s_sTPxMm) {
        int c_JvSEzQ = 0;
        for (int i = 0; i < s_sTPxMm.length(); i++) {
            char c_CedBzs = Character.toLowerCase(s_sTPxMm.charAt(i));
            if (c_CedBzs=='a'||c_CedBzs=='e'||c_CedBzs=='i'||c_CedBzs=='o'||c_CedBzs=='u') c_JvSEzQ++;
        }
        return c_JvSEzQ;
    }
}
