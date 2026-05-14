public class T2_count_vowels_000134_B {
    public static int contaVogais(String s_KiMoRu) {
        int c_uYidhi = 0;
        for (int i = 0; i < s_KiMoRu.length(); i++) {
            char c_wuWuHe = Character.toLowerCase(s_KiMoRu.charAt(i));
            if (c_wuWuHe=='a'||c_wuWuHe=='e'||c_wuWuHe=='i'||c_wuWuHe=='o'||c_wuWuHe=='u') c_uYidhi++;
        }
        return c_uYidhi;
    }
}
