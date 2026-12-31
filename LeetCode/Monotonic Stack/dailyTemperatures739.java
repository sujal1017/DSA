import java.util.*;

public class dailyTemperatures739{
    public int[] Solution(int [] temp){
        Stack<Integer> stack = new Stack<>();
        int [] result = new int[temp.length];
        for(int i=0;i<temp.length;i++){
            while(!stack.isEmpty() && temp[stack.peek()]<temp[i]){
                int pop = stack.pop();
                result[pop] = i - pop;
            }
            stack.push(i);
        }
        return result;
    }
    public static void main(String[] args) {
        int [] temp = {73,74,75,71,69,72,76,73};
        dailyTemperatures739 obj = new dailyTemperatures739();
        int [] ans = obj.Solution(temp);
        System.out.println(Arrays.toString(ans));
    }
}