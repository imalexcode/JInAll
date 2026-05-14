public class T2_count_vowels_000330_B {
    public static int contaVogais2(String s_OmpQpm) {
        int c_sBDCtm = 0;
        for (int i = 0; i < s_OmpQpm.length(); i++) {
            char c_wqmrKm = Character.toLowerCase(s_OmpQpm.charAt(i));
            if (c_wqmrKm=='a'||c_wqmrKm=='e'||c_wqmrKm=='i'||c_wqmrKm=='o'||c_wqmrKm=='u') c_sBDCtm++;
        }
        return c_sBDCtm;
    }
}
