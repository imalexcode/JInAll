public class T2_count_vowels_000114_B {
    public static int contaVogais2(String s_siZqml) {
        int c_KsblwH = 0;
        for (int i = 0; i < s_siZqml.length(); i++) {
            char c_OCORUD = Character.toLowerCase(s_siZqml.charAt(i));
            if (c_OCORUD=='a'||c_OCORUD=='e'||c_OCORUD=='i'||c_OCORUD=='o'||c_OCORUD=='u') c_KsblwH++;
        }
        return c_KsblwH;
    }
}
