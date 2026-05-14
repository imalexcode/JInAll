public class T2_count_vowels_000070_B {
    public static int contaVogais2(String s_VUIowU) {
        int c_vfRwXZ = 0;
        for (int i = 0; i < s_VUIowU.length(); i++) {
            char c_mYFKKy = Character.toLowerCase(s_VUIowU.charAt(i));
            if (c_mYFKKy=='a'||c_mYFKKy=='e'||c_mYFKKy=='i'||c_mYFKKy=='o'||c_mYFKKy=='u') c_vfRwXZ++;
        }
        return c_vfRwXZ;
    }
}
