public class T2_count_vowels_000850_B {
    public static int contaVogais2(String s_wrYNet) {
        int c_YmiIQI = 0;
        for (int i = 0; i < s_wrYNet.length(); i++) {
            char c_yWbQUo = Character.toLowerCase(s_wrYNet.charAt(i));
            if (c_yWbQUo=='a'||c_yWbQUo=='e'||c_yWbQUo=='i'||c_yWbQUo=='o'||c_yWbQUo=='u') c_YmiIQI++;
        }
        return c_YmiIQI;
    }
}
