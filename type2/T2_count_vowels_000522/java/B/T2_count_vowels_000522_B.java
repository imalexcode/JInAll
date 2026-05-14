public class T2_count_vowels_000522_B {
    public static int contaVogais(String s_wKOLut) {
        int c_CSArxT = 0;
        for (int i = 0; i < s_wKOLut.length(); i++) {
            char c_CSfjIx = Character.toLowerCase(s_wKOLut.charAt(i));
            if (c_CSfjIx=='a'||c_CSfjIx=='e'||c_CSfjIx=='i'||c_CSfjIx=='o'||c_CSfjIx=='u') c_CSArxT++;
        }
        return c_CSArxT;
    }
}
