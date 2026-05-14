public class T2_count_vowels_000158_B {
    public static int contaVogais2(String s_CDVCsu) {
        int c_bHFlAV = 0;
        for (int i = 0; i < s_CDVCsu.length(); i++) {
            char c_WrIKfN = Character.toLowerCase(s_CDVCsu.charAt(i));
            if (c_WrIKfN=='a'||c_WrIKfN=='e'||c_WrIKfN=='i'||c_WrIKfN=='o'||c_WrIKfN=='u') c_bHFlAV++;
        }
        return c_bHFlAV;
    }
}
