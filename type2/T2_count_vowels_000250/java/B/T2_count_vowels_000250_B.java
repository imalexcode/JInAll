public class T2_count_vowels_000250_B {
    public static int contaVogais(String s_PKAFHx) {
        int c_QTFpAA = 0;
        for (int i = 0; i < s_PKAFHx.length(); i++) {
            char c_gXqVhr = Character.toLowerCase(s_PKAFHx.charAt(i));
            if (c_gXqVhr=='a'||c_gXqVhr=='e'||c_gXqVhr=='i'||c_gXqVhr=='o'||c_gXqVhr=='u') c_QTFpAA++;
        }
        return c_QTFpAA;
    }
}
