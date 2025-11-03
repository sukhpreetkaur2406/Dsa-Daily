public class Anagram {
    public static void main(String[] args) {
        String a = "cat";
        String b = "bat";
        boolean anagram = true; // assume true unless proven false
        boolean visited[] = new boolean[b.length()];

        if (a.length() == b.length()) {
            for (int i = 0; i < a.length(); i++) {
                char c = a.charAt(i);
                boolean found = false;

                for (int j = 0; j < b.length(); j++) {
                    if (b.charAt(j) == c && !visited[j]) {
                        visited[j] = true; // mark as matched
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    anagram = false;
                    break;
                }
            }
        } else {
            anagram = false;
        }

        if (anagram) {
            System.out.println("anagram");
        } else {
            System.out.println("not anagram");
        }
    }
}
