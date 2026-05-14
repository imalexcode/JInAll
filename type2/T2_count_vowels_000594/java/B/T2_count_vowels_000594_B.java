public class T2_count_vowels_000594_B {
    public static int contaVogais2(String s_pEYOiX) {
        int c_IgNxEt = 0;
        for (int i = 0; i < s_pEYOiX.length(); i++) {
            char c_iiysqF = Character.toLowerCase(s_pEYOiX.charAt(i));
            if (c_iiysqF=='a'||c_iiysqF=='e'||c_iiysqF=='i'||c_iiysqF=='o'||c_iiysqF=='u') c_IgNxEt++;
        }
        return c_IgNxEt;
    }
}
