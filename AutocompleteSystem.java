import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isEnd;
    PriorityQueue<WordFreq> top5;

    public TrieNode() {
        top5 = new PriorityQueue<>((a, b) -> a.freq - b.freq); // min heap
    }
}

class WordFreq {
    String word;
    int freq;

    WordFreq(String word, int freq) {
        this.word = word;
        this.freq = freq;
    }
}

public class AutocompleteSystem {

    private TrieNode root = new TrieNode();
    private Map<String, Integer> frequencyMap = new HashMap<>();

    public static void main(String[] args) {
        AutocompleteSystem sys = new AutocompleteSystem();
        // prepare some sample data for demonstration
        sys.insert("hello");
        sys.insert("helium");
        sys.insert("hello");
        sys.insert("helicopter");
        sys.insert("help");
        sys.insert("hello");
        sys.insert("helix");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a prefix (type 'exit' to quit): ");
        while (scanner.hasNextLine()) {
            String prefix = scanner.nextLine().trim();
            if (prefix.equalsIgnoreCase("exit")) {
                break;
            }
            List<String> results = sys.search(prefix);
            System.out.println("Words containing prefix '" + prefix + "': " + results);
            System.out.print("Enter a prefix (type 'exit' to quit): ");
        }
        scanner.close();
    }

    public void insert(String word) {
        frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        int freq = frequencyMap.get(word);

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);

            updateTop5(node, word, freq);
        }
        node.isEnd = true;
    }

    private void updateTop5(TrieNode node, String word, int freq) {
        node.top5.removeIf(wf -> wf.word.equals(word));
        node.top5.offer(new WordFreq(word, freq));

        if (node.top5.size() > 5) {
            node.top5.poll();
        }
    }

    public List<String> search(String prefix) {
        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c))
                return new ArrayList<>();
            node = node.children.get(c);
        }

        List<WordFreq> list = new ArrayList<>(node.top5);
        list.sort((a, b) -> b.freq - a.freq);

        List<String> result = new ArrayList<>();
        for (WordFreq wf : list) {
            result.add(wf.word);
        }

        return result;
    }
}