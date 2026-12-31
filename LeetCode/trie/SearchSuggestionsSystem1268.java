import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Node{
    Node [] links = new Node[26];
    List<String> suggestion = new ArrayList<>();
}
public class SearchSuggestionsSystem1268{
    public void insert(Node root, String word){
        Node node = root;
        for(char ch : word.toCharArray()){
            int index = ch - 'a';
            if(node.links[index] == null){
                node.links[index] = new Node();
            }
            node = node.links[index];
            if(node.suggestion.size()<3){
                node.suggestion.add(word);
            }
        }
    }
    public List<List<String>> suggestedProduct (String [] products, String searchWord){
        Arrays.sort(products);
        Node root = new Node();
        for(String product : products){
            insert(root, product);
        }
        List<List<String>> result = new ArrayList<>();
        Node node = root;
        for(char ch : searchWord.toCharArray()){
            int index = ch - 'a';
            if(node != null){
                node = node.links[index];
            }
            if(node != null){
                result.add(node.suggestion);
            }
            else{
                result.add(new ArrayList<>());
            }
        }
        return result;
    }
    public static void main(String[] args) {
        SearchSuggestionsSystem1268 obj = new SearchSuggestionsSystem1268();
        String [] products = {"mobile", "mouse", "moneypot", "monitor", "mousepad"};
        String searchWord = "mouse";
        List<List<String>> result = obj.suggestedProduct(products, searchWord);
        for (List<String> suggestion : result) {
        System.out.println(suggestion);
        }

    }
}