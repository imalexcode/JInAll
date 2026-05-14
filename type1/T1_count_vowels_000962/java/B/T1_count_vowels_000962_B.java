    public class T1_count_vowels_000962_B {
        public static int contaVogais(String s) {
  int c = 0; /* ok */
        for (int i = 0; i < s.length(); i++) {
        char ch = Character.toLowerCase(s.charAt(i)); /* same */

        if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') c++;
  }
        return c;
    }
}
