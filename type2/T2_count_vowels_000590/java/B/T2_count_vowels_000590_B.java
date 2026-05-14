public class T2_count_vowels_000590_B {
    public static int contaVogais(String s_cjmSHB) {
        int c_eUfJoC = 0;
        for (int i = 0; i < s_cjmSHB.length(); i++) {
            char c_pZCIof = Character.toLowerCase(s_cjmSHB.charAt(i));
            if (c_pZCIof=='a'||c_pZCIof=='e'||c_pZCIof=='i'||c_pZCIof=='o'||c_pZCIof=='u') c_eUfJoC++;
        }
        return c_eUfJoC;
    }
}
