public class T2_count_vowels_000370_B {
    public static int contaVogais2(String s_ZPJxeV) {
        int c_vjntAM = 0;
        for (int i = 0; i < s_ZPJxeV.length(); i++) {
            char c_FAeEfu = Character.toLowerCase(s_ZPJxeV.charAt(i));
            if (c_FAeEfu=='a'||c_FAeEfu=='e'||c_FAeEfu=='i'||c_FAeEfu=='o'||c_FAeEfu=='u') c_vjntAM++;
        }
        return c_vjntAM;
    }
}
