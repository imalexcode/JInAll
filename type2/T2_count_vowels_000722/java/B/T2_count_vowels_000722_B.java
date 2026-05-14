public class T2_count_vowels_000722_B {
    public static int contaVogais2(String s_ftUmuy) {
        int c_CLMnoJ = 0;
        for (int i = 0; i < s_ftUmuy.length(); i++) {
            char c_dpcGsS = Character.toLowerCase(s_ftUmuy.charAt(i));
            if (c_dpcGsS=='a'||c_dpcGsS=='e'||c_dpcGsS=='i'||c_dpcGsS=='o'||c_dpcGsS=='u') c_CLMnoJ++;
        }
        return c_CLMnoJ;
    }
}
