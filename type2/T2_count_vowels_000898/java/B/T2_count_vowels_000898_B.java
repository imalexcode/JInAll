public class T2_count_vowels_000898_B {
    public static int contaVogais2(String s_fsexaG) {
        int c_Fvxttq = 0;
        for (int i = 0; i < s_fsexaG.length(); i++) {
            char c_vadzGd = Character.toLowerCase(s_fsexaG.charAt(i));
            if (c_vadzGd=='a'||c_vadzGd=='e'||c_vadzGd=='i'||c_vadzGd=='o'||c_vadzGd=='u') c_Fvxttq++;
        }
        return c_Fvxttq;
    }
}
