public class T2_count_vowels_000742_B {
    public static int contaVogais2(String s_vbiFsR) {
        int c_gmszGd = 0;
        for (int i = 0; i < s_vbiFsR.length(); i++) {
            char c_EtfVnn = Character.toLowerCase(s_vbiFsR.charAt(i));
            if (c_EtfVnn=='a'||c_EtfVnn=='e'||c_EtfVnn=='i'||c_EtfVnn=='o'||c_EtfVnn=='u') c_gmszGd++;
        }
        return c_gmszGd;
    }
}
