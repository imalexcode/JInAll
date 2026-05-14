public class T2_count_vowels_000490_B {
    public static int contaVogais2(String s_NoMlDE) {
        int c_hKEQwZ = 0;
        for (int i = 0; i < s_NoMlDE.length(); i++) {
            char c_qBxeJh = Character.toLowerCase(s_NoMlDE.charAt(i));
            if (c_qBxeJh=='a'||c_qBxeJh=='e'||c_qBxeJh=='i'||c_qBxeJh=='o'||c_qBxeJh=='u') c_hKEQwZ++;
        }
        return c_hKEQwZ;
    }
}
