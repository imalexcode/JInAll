public class T2_count_vowels_000058_B {
    public static int contaVogais(String s_jwnDat) {
        int c_NOPEGa = 0;
        for (int i = 0; i < s_jwnDat.length(); i++) {
            char c_lgbxBv = Character.toLowerCase(s_jwnDat.charAt(i));
            if (c_lgbxBv=='a'||c_lgbxBv=='e'||c_lgbxBv=='i'||c_lgbxBv=='o'||c_lgbxBv=='u') c_NOPEGa++;
        }
        return c_NOPEGa;
    }
}
