public class T2_count_vowels_000686_B {
    public static int contaVogais2(String s_RfeLlt) {
        int c_RHqLul = 0;
        for (int i = 0; i < s_RfeLlt.length(); i++) {
            char c_kqlGKH = Character.toLowerCase(s_RfeLlt.charAt(i));
            if (c_kqlGKH=='a'||c_kqlGKH=='e'||c_kqlGKH=='i'||c_kqlGKH=='o'||c_kqlGKH=='u') c_RHqLul++;
        }
        return c_RHqLul;
    }
}
