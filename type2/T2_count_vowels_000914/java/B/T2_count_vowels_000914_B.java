public class T2_count_vowels_000914_B {
    public static int contaVogais2(String s_tKiieq) {
        int c_RLLgWz = 0;
        for (int i = 0; i < s_tKiieq.length(); i++) {
            char c_GpOofZ = Character.toLowerCase(s_tKiieq.charAt(i));
            if (c_GpOofZ=='a'||c_GpOofZ=='e'||c_GpOofZ=='i'||c_GpOofZ=='o'||c_GpOofZ=='u') c_RLLgWz++;
        }
        return c_RLLgWz;
    }
}
