public class T2_count_vowels_000702_B {
    public static int contaVogais2(String s_Redljh) {
        int c_QOsKgs = 0;
        for (int i = 0; i < s_Redljh.length(); i++) {
            char c_RyZorj = Character.toLowerCase(s_Redljh.charAt(i));
            if (c_RyZorj=='a'||c_RyZorj=='e'||c_RyZorj=='i'||c_RyZorj=='o'||c_RyZorj=='u') c_QOsKgs++;
        }
        return c_QOsKgs;
    }
}
