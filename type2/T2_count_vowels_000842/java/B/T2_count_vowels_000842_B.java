public class T2_count_vowels_000842_B {
    public static int contaVogais2(String s_GhaUqq) {
        int c_VpuLKg = 0;
        for (int i = 0; i < s_GhaUqq.length(); i++) {
            char c_VOYVSg = Character.toLowerCase(s_GhaUqq.charAt(i));
            if (c_VOYVSg=='a'||c_VOYVSg=='e'||c_VOYVSg=='i'||c_VOYVSg=='o'||c_VOYVSg=='u') c_VpuLKg++;
        }
        return c_VpuLKg;
    }
}
