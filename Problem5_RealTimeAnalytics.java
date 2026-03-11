import java.util.*;

public class Problem5_RealTimeAnalytics {

    static class AnalyticsSystem {

        HashMap<String, Integer> pageViews = new HashMap<>();
        HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();
        HashMap<String, Integer> trafficSources = new HashMap<>();

        public void processEvent(String url, String userId, String source) {

            pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

            uniqueVisitors.putIfAbsent(url, new HashSet<>());
            uniqueVisitors.get(url).add(userId);

            trafficSources.put(source, trafficSources.getOrDefault(source, 0) + 1);
        }

        public void getDashboard() {

            System.out.println("\nTop Pages:");

            PriorityQueue<Map.Entry<String, Integer>> pq =
                    new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

            pq.addAll(pageViews.entrySet());

            int count = 0;

            while (!pq.isEmpty() && count < 10) {

                Map.Entry<String, Integer> entry = pq.poll();
                String url = entry.getKey();

                System.out.println(
                        (count + 1) + ". " + url +
                        " - " + entry.getValue() +
                        " views (" + uniqueVisitors.get(url).size() + " unique)");

                count++;
            }

            System.out.println("\nTraffic Sources:");

            int total = 0;
            for (int v : trafficSources.values()) total += v;

            for (String source : trafficSources.keySet()) {

                int val = trafficSources.get(source);
                double percent = (val * 100.0) / total;

                System.out.println(source + ": " + String.format("%.2f", percent) + "%");
            }
        }
    }

    public static void main(String[] args) {

        AnalyticsSystem system = new AnalyticsSystem();

        system.processEvent("/article/breaking-news", "user1", "Google");
        system.processEvent("/article/breaking-news", "user2", "Facebook");
        system.processEvent("/sports/championship", "user3", "Direct");
        system.processEvent("/article/breaking-news", "user4", "Google");
        system.processEvent("/sports/championship", "user1", "Google");
        system.processEvent("/tech/ai-news", "user5", "Direct");

        system.getDashboard();
    }
}