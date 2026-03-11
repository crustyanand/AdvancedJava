import java.util.*;

public class Problem7_AutocompleteSystem {

    static class Autocomplete {

        HashMap<String, Integer> queryFrequency = new HashMap<>();

        public void updateFrequency(String query) {

            queryFrequency.put(query, queryFrequency.getOrDefault(query, 0) + 1);
        }

        public List<String> search(String prefix) {

            PriorityQueue<Map.Entry<String, Integer>> pq =
                    new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

            for (Map.Entry<String, Integer> entry : queryFrequency.entrySet()) {

                if (entry.getKey().startsWith(prefix)) {
                    pq.add(entry);
                }
            }

            List<String> result = new ArrayList<>();

            int k = 0;

            while (!pq.isEmpty() && k < 10) {
                result.add(pq.poll().getKey());
                k++;
            }

            return result;
        }
    }

    public static void main(String[] args) {

        Autocomplete system = new Autocomplete();

        system.updateFrequency("java tutorial");
        system.updateFrequency("javascript guide");
        system.updateFrequency("java download");
        system.updateFrequency("java tutorial");
        system.updateFrequency("java streams");

        List<String> suggestions = system.search("jav");

        System.out.println("Suggestions for 'jav':");

        int i = 1;

        for (String s : suggestions) {
            System.out.println(i + ". " + s);
            i++;
        }
    }
}