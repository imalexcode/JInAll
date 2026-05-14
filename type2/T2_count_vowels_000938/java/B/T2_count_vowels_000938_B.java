public class T2_count_vowels_000938_B {
    public static int contaVogais2(String s_CeUVvL) {
        int c_pTapvZ = 0;
        for (int i = 0; i < s_CeUVvL.length(); i++) {
            char c_jUTFCu = Character.toLowerCase(s_CeUVvL.charAt(i));
            if (c_jUTFCu=='a'||c_jUTFCu=='e'||c_jUTFCu=='i'||c_jUTFCu=='o'||c_jUTFCu=='u') c_pTapvZ++;
        }
        return c_pTapvZ;
    }
}
