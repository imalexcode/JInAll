public class T2_count_vowels_000162_B {
    public static int contaVogais2(String s_dNfiXA) {
        int c_hnLcJm = 0;
        for (int i = 0; i < s_dNfiXA.length(); i++) {
            char c_lUzQSF = Character.toLowerCase(s_dNfiXA.charAt(i));
            if (c_lUzQSF=='a'||c_lUzQSF=='e'||c_lUzQSF=='i'||c_lUzQSF=='o'||c_lUzQSF=='u') c_hnLcJm++;
        }
        return c_hnLcJm;
    }
}
