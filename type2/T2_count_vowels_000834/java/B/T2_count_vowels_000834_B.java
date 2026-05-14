public class T2_count_vowels_000834_B {
    public static int contaVogais2(String s_FhLrWH) {
        int c_khvXag = 0;
        for (int i = 0; i < s_FhLrWH.length(); i++) {
            char c_PJygSe = Character.toLowerCase(s_FhLrWH.charAt(i));
            if (c_PJygSe=='a'||c_PJygSe=='e'||c_PJygSe=='i'||c_PJygSe=='o'||c_PJygSe=='u') c_khvXag++;
        }
        return c_khvXag;
    }
}
