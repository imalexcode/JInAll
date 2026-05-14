public class T2_count_vowels_000454_B {
    public static int contaVogais2(String s_kIzRfB) {
        int c_BjaQYh = 0;
        for (int i = 0; i < s_kIzRfB.length(); i++) {
            char c_gNaEkZ = Character.toLowerCase(s_kIzRfB.charAt(i));
            if (c_gNaEkZ=='a'||c_gNaEkZ=='e'||c_gNaEkZ=='i'||c_gNaEkZ=='o'||c_gNaEkZ=='u') c_BjaQYh++;
        }
        return c_BjaQYh;
    }
}
