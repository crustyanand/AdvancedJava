import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;
    String account;
    long timestamp;

    Transaction(int id, int amount, String merchant, String account, long timestamp) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.timestamp = timestamp;
    }

    public String toString() {
        return "Transaction{id=" + id + ", amount=" + amount + ", merchant=" + merchant + ", account=" + account + "}";
    }
}

public class FinancialTransactionAnalyzer {

    List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public List<List<Transaction>> findTwoSum(int target) {
        Map<Integer, Transaction> map = new HashMap<>();
        List<List<Transaction>> result = new ArrayList<>();

        for (Transaction t : transactions) {
            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                result.add(Arrays.asList(map.get(complement), t));
            }

            map.put(t.amount, t);
        }

        return result;
    }

    public List<List<Transaction>> findTwoSumWithTimeWindow(int target, long windowMillis) {
        Map<Integer, Transaction> map = new HashMap<>();
        List<List<Transaction>> result = new ArrayList<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {
                Transaction other = map.get(complement);

                if (Math.abs(t.timestamp - other.timestamp) <= windowMillis) {
                    result.add(Arrays.asList(other, t));
                }
            }

            map.put(t.amount, t);
        }

        return result;
    }

    public List<List<Transaction>> findKSum(int k, int target) {
        List<List<Transaction>> result = new ArrayList<>();
        kSumHelper(0, k, target, new ArrayList<>(), result);
        return result;
    }

    private void kSumHelper(int start, int k, int target, List<Transaction> current, List<List<Transaction>> result) {

        if (k == 0 && target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        if (k == 0) return;

        for (int i = start; i < transactions.size(); i++) {

            Transaction t = transactions.get(i);

            current.add(t);

            kSumHelper(i + 1, k - 1, target - t.amount, current, result);

            current.remove(current.size() - 1);
        }
    }

    public List<List<Transaction>> detectDuplicates() {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "_" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());

            map.get(key).add(t);
        }

        List<List<Transaction>> duplicates = new ArrayList<>();

        for (List<Transaction> list : map.values()) {

            Set<String> accounts = new HashSet<>();

            for (Transaction t : list) {
                accounts.add(t.account);
            }

            if (accounts.size() > 1) {
                duplicates.add(list);
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {

        FinancialTransactionAnalyzer system = new FinancialTransactionAnalyzer();

        long now = System.currentTimeMillis();

        system.addTransaction(new Transaction(1, 500, "StoreA", "acc1", now));
        system.addTransaction(new Transaction(2, 300, "StoreB", "acc2", now + 1000));
        system.addTransaction(new Transaction(3, 200, "StoreC", "acc3", now + 2000));
        system.addTransaction(new Transaction(4, 500, "StoreA", "acc4", now + 3000));

        System.out.println("Two Sum target 500:");
        System.out.println(system.findTwoSum(500));

        System.out.println("\nTwo Sum with 1 hour window:");
        System.out.println(system.findTwoSumWithTimeWindow(500, 3600000));

        System.out.println("\nK Sum (k=3 target=1000):");
        System.out.println(system.findKSum(3, 1000));

        System.out.println("\nDuplicate transactions:");
        System.out.println(system.detectDuplicates());
    }
}