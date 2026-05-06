import java.util.*;

public class Main {

    public static int maxCyclicSum(String s) {
        int n = s.length();
        String str = s + s;
        
        Set<Character> set = new HashSet<>();
        
        int left = 0, currSum = 0, maxSum = 0;
        
        for (int right = 0; right < str.length(); right++) {
            
            while (set.contains(str.charAt(right))) {
                char ch = str.charAt(left);
                set.remove(ch);
                currSum -= (ch - 'a' + 1);
                left++;
            }
            
            char ch = str.charAt(right);
            set.add(ch);
            currSum += (ch - 'a' + 1);
            
            if (right - left + 1 > n) {
                char leftChar = str.charAt(left);
                set.remove(leftChar);
                currSum -= (leftChar - 'a' + 1);
                left++;
            }
            
            maxSum = Math.max(maxSum, currSum);
        }
        
        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        System.out.println(maxCyclicSum(s));
        sc.close();
    }
}
