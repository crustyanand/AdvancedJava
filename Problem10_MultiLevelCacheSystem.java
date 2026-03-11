import java.util.*;

class VideoData {
    String videoId;
    String content;

    VideoData(String videoId, String content) {
        this.videoId = videoId;
        this.content = content;
    }

    public String toString() {
        return videoId;
    }
}

class LRUCache<K,V> extends LinkedHashMap<K,V> {

    private int capacity;

    LRUCache(int capacity) {
        super(capacity,0.75f,true);
        this.capacity = capacity;
    }

    protected boolean removeEldestEntry(Map.Entry<K,V> eldest) {
        return size() > capacity;
    }
}

public class MultiLevelCacheSystem {

    private LRUCache<String,VideoData> L1;
    private Map<String,VideoData> L2;
    private Map<String,VideoData> database;

    private Map<String,Integer> accessCount = new HashMap<>();

    private int l1Hits = 0;
    private int l2Hits = 0;
    private int dbHits = 0;

    public MultiLevelCacheSystem() {

        L1 = new LRUCache<>(10000);
        L2 = new HashMap<>();
        database = new HashMap<>();

        for(int i=1;i<=5;i++) {
            database.put("video_"+i,new VideoData("video_"+i,"DATA_"+i));
        }
    }

    public VideoData getVideo(String videoId) {

        if(L1.containsKey(videoId)) {
            l1Hits++;
            System.out.println("L1 Cache HIT");
            return L1.get(videoId);
        }

        if(L2.containsKey(videoId)) {
            l2Hits++;
            System.out.println("L2 Cache HIT");

            VideoData data = L2.get(videoId);

            accessCount.put(videoId, accessCount.getOrDefault(videoId,0)+1);

            if(accessCount.get(videoId) > 2) {
                L1.put(videoId,data);
            }

            return data;
        }

        if(database.containsKey(videoId)) {
            dbHits++;
            System.out.println("Database HIT");

            VideoData data = database.get(videoId);

            L2.put(videoId,data);
            accessCount.put(videoId,1);

            return data;
        }

        return null;
    }

    public void getStatistics() {

        int total = l1Hits + l2Hits + dbHits;

        System.out.println("\nCache Statistics");

        System.out.println("L1 Hits: " + l1Hits);
        System.out.println("L2 Hits: " + l2Hits);
        System.out.println("DB Hits: " + dbHits);

        if(total > 0) {
            System.out.println("L1 Hit Rate: " + (l1Hits*100.0/total) + "%");
            System.out.println("L2 Hit Rate: " + (l2Hits*100.0/total) + "%");
            System.out.println("DB Hit Rate: " + (dbHits*100.0/total) + "%");
        }
    }

    public static void main(String[] args) {

        MultiLevelCacheSystem cache = new MultiLevelCacheSystem();

        System.out.println(cache.getVideo("video_1"));

        System.out.println(cache.getVideo("video_1"));

        System.out.println(cache.getVideo("video_2"));

        System.out.println(cache.getVideo("video_1"));

        cache.getStatistics();
    }
}