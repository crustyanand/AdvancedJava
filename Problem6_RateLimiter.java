import java.util.*;

public class Problem6_RateLimiter {

    static class TokenBucket {

        int tokens;
        int maxTokens;
        long lastRefillTime;
        int refillRate;

        TokenBucket(int maxTokens, int refillRate) {

            this.tokens = maxTokens;
            this.maxTokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefillTime = System.currentTimeMillis();
        }

        public void refill() {

            long now = System.currentTimeMillis();
            long elapsed = now - lastRefillTime;

            int tokensToAdd = (int)(elapsed / 1000) * refillRate;

            if (tokensToAdd > 0) {
                tokens = Math.min(maxTokens, tokens + tokensToAdd);
                lastRefillTime = now;
            }
        }

        public boolean allowRequest() {

            refill();

            if (tokens > 0) {
                tokens--;
                return true;
            }

            return false;
        }
    }

    static class RateLimiter {

        HashMap<String, TokenBucket> clients = new HashMap<>();

        int LIMIT = 10;

        public boolean checkRateLimit(String clientId) {

            clients.putIfAbsent(clientId, new TokenBucket(LIMIT, LIMIT / 3600));

            TokenBucket bucket = clients.get(clientId);

            boolean allowed = bucket.allowRequest();

            if (allowed)
                System.out.println("Allowed (" + bucket.tokens + " requests remaining)");
            else
                System.out.println("Denied - Rate limit exceeded");

            return allowed;
        }
    }

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();

        for (int i = 0; i < 12; i++) {
            limiter.checkRateLimit("abc123");
        }
    }
}