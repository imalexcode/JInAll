public class T2_count_vowels_000194_B {
    public static int contaVogais2(String s_iXSPqA) {
        int c_mfTLnq = 0;
        for (int i = 0; i < s_iXSPqA.length(); i++) {
            char c_cAtouM = Character.toLowerCase(s_iXSPqA.charAt(i));
            if (c_cAtouM=='a'||c_cAtouM=='e'||c_cAtouM=='i'||c_cAtouM=='o'||c_cAtouM=='u') c_mfTLnq++;
        }
        return c_mfTLnq;
    }
}
