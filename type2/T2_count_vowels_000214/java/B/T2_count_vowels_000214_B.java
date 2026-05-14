public class T2_count_vowels_000214_B {
    public static int contaVogais(String s_NRwpwx) {
        int c_bjsHrD = 0;
        for (int i = 0; i < s_NRwpwx.length(); i++) {
            char c_HvXTOn = Character.toLowerCase(s_NRwpwx.charAt(i));
            if (c_HvXTOn=='a'||c_HvXTOn=='e'||c_HvXTOn=='i'||c_HvXTOn=='o'||c_HvXTOn=='u') c_bjsHrD++;
        }
        return c_bjsHrD;
    }
}
