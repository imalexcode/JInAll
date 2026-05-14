public class T2_count_vowels_000598_B {
    public static int contaVogais2(String s_ozsbjf) {
        int c_qcfVew = 0;
        for (int i = 0; i < s_ozsbjf.length(); i++) {
            char c_idaVGb = Character.toLowerCase(s_ozsbjf.charAt(i));
            if (c_idaVGb=='a'||c_idaVGb=='e'||c_idaVGb=='i'||c_idaVGb=='o'||c_idaVGb=='u') c_qcfVew++;
        }
        return c_qcfVew;
    }
}
