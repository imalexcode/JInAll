public class T2_count_vowels_000782_B {
    public static int contaVogais(String s_vYrfWS) {
        int c_KQuLrB = 0;
        for (int i = 0; i < s_vYrfWS.length(); i++) {
            char c_KJjYoI = Character.toLowerCase(s_vYrfWS.charAt(i));
            if (c_KJjYoI=='a'||c_KJjYoI=='e'||c_KJjYoI=='i'||c_KJjYoI=='o'||c_KJjYoI=='u') c_KQuLrB++;
        }
        return c_KQuLrB;
    }
}
