public class T2_count_vowels_000310_B {
    public static int contaVogais2(String s_cQHKfO) {
        int c_zMRCfe = 0;
        for (int i = 0; i < s_cQHKfO.length(); i++) {
            char c_qGFRoa = Character.toLowerCase(s_cQHKfO.charAt(i));
            if (c_qGFRoa=='a'||c_qGFRoa=='e'||c_qGFRoa=='i'||c_qGFRoa=='o'||c_qGFRoa=='u') c_zMRCfe++;
        }
        return c_zMRCfe;
    }
}
