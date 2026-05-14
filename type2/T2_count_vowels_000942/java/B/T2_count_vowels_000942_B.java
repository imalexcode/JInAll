public class T2_count_vowels_000942_B {
    public static int contaVogais2(String s_RjPVwk) {
        int c_uxbeIe = 0;
        for (int i = 0; i < s_RjPVwk.length(); i++) {
            char c_ubeifk = Character.toLowerCase(s_RjPVwk.charAt(i));
            if (c_ubeifk=='a'||c_ubeifk=='e'||c_ubeifk=='i'||c_ubeifk=='o'||c_ubeifk=='u') c_uxbeIe++;
        }
        return c_uxbeIe;
    }
}
