public class T2_count_vowels_000886_B {
    public static int contaVogais(String s_gkpzEk) {
        int c_hBRdvl = 0;
        for (int i = 0; i < s_gkpzEk.length(); i++) {
            char c_LxmkgI = Character.toLowerCase(s_gkpzEk.charAt(i));
            if (c_LxmkgI=='a'||c_LxmkgI=='e'||c_LxmkgI=='i'||c_LxmkgI=='o'||c_LxmkgI=='u') c_hBRdvl++;
        }
        return c_hBRdvl;
    }
}
