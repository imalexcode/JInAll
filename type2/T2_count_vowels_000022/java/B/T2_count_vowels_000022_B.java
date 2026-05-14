public class T2_count_vowels_000022_B {
    public static int contaVogais2(String s_BPlaUb) {
        int c_ZuvQRB = 0;
        for (int i = 0; i < s_BPlaUb.length(); i++) {
            char c_olLknA = Character.toLowerCase(s_BPlaUb.charAt(i));
            if (c_olLknA=='a'||c_olLknA=='e'||c_olLknA=='i'||c_olLknA=='o'||c_olLknA=='u') c_ZuvQRB++;
        }
        return c_ZuvQRB;
    }
}
