public class T2_count_vowels_000706_B {
    public static int contaVogais2(String s_pCbUkm) {
        int c_nbdTAc = 0;
        for (int i = 0; i < s_pCbUkm.length(); i++) {
            char c_vqksPl = Character.toLowerCase(s_pCbUkm.charAt(i));
            if (c_vqksPl=='a'||c_vqksPl=='e'||c_vqksPl=='i'||c_vqksPl=='o'||c_vqksPl=='u') c_nbdTAc++;
        }
        return c_nbdTAc;
    }
}
