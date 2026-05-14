public class T2_count_vowels_000054_B {
    public static int contaVogais(String s_fFkVHn) {
        int c_VsNNFQ = 0;
        for (int i = 0; i < s_fFkVHn.length(); i++) {
            char c_QKkyWA = Character.toLowerCase(s_fFkVHn.charAt(i));
            if (c_QKkyWA=='a'||c_QKkyWA=='e'||c_QKkyWA=='i'||c_QKkyWA=='o'||c_QKkyWA=='u') c_VsNNFQ++;
        }
        return c_VsNNFQ;
    }
}
