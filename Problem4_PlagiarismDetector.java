import java.util.*;

public class Problem4_PlagiarismDetector {

    static class PlagiarismSystem {

        private HashMap<String, Set<String>> ngramIndex = new HashMap<>();
        private int N = 5;

        public List<String> extractNgrams(String text) {

            String[] words = text.toLowerCase().split("\\s+");
            List<String> ngrams = new ArrayList<>();

            for (int i = 0; i <= words.length - N; i++) {

                StringBuilder sb = new StringBuilder();

                for (int j = 0; j < N; j++) {
                    sb.append(words[i + j]).append(" ");
                }

                ngrams.add(sb.toString().trim());
            }

            return ngrams;
        }

        public void addDocument(String docId, String text) {

            List<String> ngrams = extractNgrams(text);

            for (String ngram : ngrams) {

                ngramIndex.putIfAbsent(ngram, new HashSet<>());
                ngramIndex.get(ngram).add(docId);
            }
        }

        public int countMatches(String docId, String text) {

            List<String> ngrams = extractNgrams(text);

            int matches = 0;

            for (String ngram : ngrams) {

                if (ngramIndex.containsKey(ngram)) {
                    if (!ngramIndex.get(ngram).contains(docId)) {
                        matches++;
                    }
                }
            }

            return matches;
        }
    }

    public static void main(String[] args) {

        PlagiarismSystem system = new PlagiarismSystem();

        String essay1 = "this is a simple test document for plagiarism detection system example";
        String essay2 = "this is a simple test document used for plagiarism checking example";

        system.addDocument("essay1", essay1);

        int matches = system.countMatches("essay2", essay2);

        System.out.println("Matching n-grams: " + matches);
        System.out.println("Possible plagiarism if matches are high.");
    }
}