public class T2_count_vowels_000970_B {
    public static int contaVogais2(String s_OtKeNv) {
        int c_rwjGpK = 0;
        for (int i = 0; i < s_OtKeNv.length(); i++) {
            char c_xLZqin = Character.toLowerCase(s_OtKeNv.charAt(i));
            if (c_xLZqin=='a'||c_xLZqin=='e'||c_xLZqin=='i'||c_xLZqin=='o'||c_xLZqin=='u') c_rwjGpK++;
        }
        return c_rwjGpK;
    }
}
