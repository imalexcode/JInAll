public class T3_count_vowels_000570_B {
    public static int contaVogais(String s) {
        if (s == null || s.isEmpty()) return 0;
        int c = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') c++;
        }
        return c;
    }
}
