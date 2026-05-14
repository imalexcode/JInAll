public class T2_count_vowels_000430_B {
    public static int contaVogais2(String s_lgOehZ) {
        int c_dhnGsv = 0;
        for (int i = 0; i < s_lgOehZ.length(); i++) {
            char c_hrorgg = Character.toLowerCase(s_lgOehZ.charAt(i));
            if (c_hrorgg=='a'||c_hrorgg=='e'||c_hrorgg=='i'||c_hrorgg=='o'||c_hrorgg=='u') c_dhnGsv++;
        }
        return c_dhnGsv;
    }
}
