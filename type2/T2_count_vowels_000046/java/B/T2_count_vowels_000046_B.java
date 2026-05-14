public class T2_count_vowels_000046_B {
    public static int contaVogais2(String s_sSPgCP) {
        int c_apfeHI = 0;
        for (int i = 0; i < s_sSPgCP.length(); i++) {
            char c_kzSRdN = Character.toLowerCase(s_sSPgCP.charAt(i));
            if (c_kzSRdN=='a'||c_kzSRdN=='e'||c_kzSRdN=='i'||c_kzSRdN=='o'||c_kzSRdN=='u') c_apfeHI++;
        }
        return c_apfeHI;
    }
}
