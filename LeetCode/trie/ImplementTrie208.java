class Node {
    Node[] links = new Node[26];
    boolean flag = false;
}

public class ImplementTrie208 {
    private Node root;
    public ImplementTrie208() {
        root = new Node();
    }
    public void insert(String word) {
        Node node = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (node.links[index] == null) {
                node.links[index] = new Node();
            }
            node = node.links[index];
        }
        node.flag = true;
    }
    public boolean search(String word) {
        Node node = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (node.links[index] == null) {
                return false;
            }
            node = node.links[index];
        }
        return node.flag;
    }
    public boolean startsWith(String prefix) {
        Node node = root;
        for (char ch : prefix.toCharArray()) {
            int index = ch - 'a';
            if (node.links[index] == null) {
                return false;
            }
            node = node.links[index];
        }
        return true;
    }
    public static void main(String[] args) {
        ImplementTrie208 trie = new ImplementTrie208();
        trie.insert("apple");
        System.out.println(trie.search("apple"));
        System.out.println(trie.search("app"));
        System.out.println(trie.startsWith("app"));
        trie.insert("app");
        System.out.println(trie.search("app"));
    }
}