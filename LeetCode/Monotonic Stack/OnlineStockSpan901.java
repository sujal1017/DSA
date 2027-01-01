import java.util.ArrayList;
import java.util.Arrays;

public class OnlineStockSpan901 {
    ArrayList<Integer> list;
    public OnlineStockSpan901(){
        list = new ArrayList<>();
    }
    public int Solution(int price){
        int count = 0;
        list.add(price);
        for(int i=list.size()-1;i>=0;i--){
            if(list.get(i)<=price){
                count++;
            }
            else{
                break;
            }
        }
        return count;
    }
    public static void main(String [] args){
        OnlineStockSpan901 obj = new OnlineStockSpan901();
        int[] price = {100, 80, 60, 70, 60, 75, 85};
        int[] result = new int[price.length];

        for(int i=0;i<price.length;i++){
            result[i] = obj.Solution(price[i]);
        }
        System.out.println(Arrays.toString(result));
    }
}
