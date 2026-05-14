public class T2_count_vowels_000350_B {
    public static int contaVogais(String s_ZzbwUe) {
        int c_GaXsmg = 0;
        for (int i = 0; i < s_ZzbwUe.length(); i++) {
            char c_xkuhYU = Character.toLowerCase(s_ZzbwUe.charAt(i));
            if (c_xkuhYU=='a'||c_xkuhYU=='e'||c_xkuhYU=='i'||c_xkuhYU=='o'||c_xkuhYU=='u') c_GaXsmg++;
        }
        return c_GaXsmg;
    }
}
