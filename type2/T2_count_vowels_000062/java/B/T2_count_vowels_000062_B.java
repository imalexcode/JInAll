public class T2_count_vowels_000062_B {
    public static int contaVogais2(String s_lTfBCX) {
        int c_bOxHIr = 0;
        for (int i = 0; i < s_lTfBCX.length(); i++) {
            char c_qJetDC = Character.toLowerCase(s_lTfBCX.charAt(i));
            if (c_qJetDC=='a'||c_qJetDC=='e'||c_qJetDC=='i'||c_qJetDC=='o'||c_qJetDC=='u') c_bOxHIr++;
        }
        return c_bOxHIr;
    }
}
