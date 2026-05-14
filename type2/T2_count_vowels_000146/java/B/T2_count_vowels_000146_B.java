public class T2_count_vowels_000146_B {
    public static int contaVogais2(String s_uQNFoS) {
        int c_cDXSNM = 0;
        for (int i = 0; i < s_uQNFoS.length(); i++) {
            char c_ilsPth = Character.toLowerCase(s_uQNFoS.charAt(i));
            if (c_ilsPth=='a'||c_ilsPth=='e'||c_ilsPth=='i'||c_ilsPth=='o'||c_ilsPth=='u') c_cDXSNM++;
        }
        return c_cDXSNM;
    }
}
