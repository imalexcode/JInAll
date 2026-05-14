public class T2_count_vowels_000106_B {
    public static int contaVogais2(String s_BRtwqy) {
        int c_ZpxFSd = 0;
        for (int i = 0; i < s_BRtwqy.length(); i++) {
            char c_bvtEBQ = Character.toLowerCase(s_BRtwqy.charAt(i));
            if (c_bvtEBQ=='a'||c_bvtEBQ=='e'||c_bvtEBQ=='i'||c_bvtEBQ=='o'||c_bvtEBQ=='u') c_ZpxFSd++;
        }
        return c_ZpxFSd;
    }
}
