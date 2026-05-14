public class T2_count_vowels_000622_B {
    public static int contaVogais2(String s_fKwCyV) {
        int c_OgXxSA = 0;
        for (int i = 0; i < s_fKwCyV.length(); i++) {
            char c_bCzRrj = Character.toLowerCase(s_fKwCyV.charAt(i));
            if (c_bCzRrj=='a'||c_bCzRrj=='e'||c_bCzRrj=='i'||c_bCzRrj=='o'||c_bCzRrj=='u') c_OgXxSA++;
        }
        return c_OgXxSA;
    }
}
