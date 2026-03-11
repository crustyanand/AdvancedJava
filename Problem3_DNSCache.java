import java.util.*;

public class Problem3_DNSCache {

    static class DNSEntry {
        String ipAddress;
        long expiryTime;

        DNSEntry(String ipAddress, long ttlSeconds) {
            this.ipAddress = ipAddress;
            this.expiryTime = System.currentTimeMillis() + ttlSeconds * 1000;
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    static class DNSCacheSystem {

        private HashMap<String, DNSEntry> cache = new HashMap<>();
        private int hits = 0;
        private int misses = 0;

        public String resolve(String domain) {

            if (cache.containsKey(domain)) {
                DNSEntry entry = cache.get(domain);

                if (!entry.isExpired()) {
                    hits++;
                    System.out.println("Cache HIT → " + entry.ipAddress);
                    return entry.ipAddress;
                }
            }

            misses++;

            String newIP = "172.217.14." + new Random().nextInt(255);

            cache.put(domain, new DNSEntry(newIP, 5));

            System.out.println("Cache MISS → Query upstream → " + newIP);

            return newIP;
        }

        public void getStats() {

            int total = hits + misses;
            double hitRate = total == 0 ? 0 : (hits * 100.0 / total);

            System.out.println("\nCache Statistics");
            System.out.println("Hits: " + hits);
            System.out.println("Misses: " + misses);
            System.out.println("Hit Rate: " + hitRate + "%");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        DNSCacheSystem dns = new DNSCacheSystem();

        dns.resolve("google.com");
        dns.resolve("google.com");

        Thread.sleep(6000);

        dns.resolve("google.com");

        dns.getStats();
    }
}
