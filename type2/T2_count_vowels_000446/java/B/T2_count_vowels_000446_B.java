public class T2_count_vowels_000446_B {
    public static int contaVogais2(String s_AOqhWj) {
        int c_VWgEmk = 0;
        for (int i = 0; i < s_AOqhWj.length(); i++) {
            char c_flumxQ = Character.toLowerCase(s_AOqhWj.charAt(i));
            if (c_flumxQ=='a'||c_flumxQ=='e'||c_flumxQ=='i'||c_flumxQ=='o'||c_flumxQ=='u') c_VWgEmk++;
        }
        return c_VWgEmk;
    }
}
