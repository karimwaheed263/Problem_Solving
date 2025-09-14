<<<<<<< HEAD
import java.util.Arrays;
import java.util.Scanner;


class Solution {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j }; // لازم return
                }
            }
        }
        return new int[] {}; // لو مفيش حل
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

         System.out.print("Enter array");
        String input = scanner.nextLine();

        // نشيل الأقواس []
        input = input.replaceAll("\\[|\\]", "");

        // نقسم الأرقام
        String[] parts = input.split(",");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i].trim());
        }

        System.out.println("enter your target");

        int target = scanner.nextInt();
        Solution solution = new Solution();
        int[] result = solution.twoSum(nums, target);

        System.out.println(Arrays.toString(result));

    }
}
=======
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
 Solution sol = new Solution();
        System.out.println( sol.isPalindrome(n));
    }
}
class Solution {
    public boolean isPalindrome(int x) {
     boolean isPalindrome = false;
        if(x<0) return isPalindrome;
        if (x ==0){isPalindrome = true;
        return isPalindrome;}
            ArrayList<Integer> revdigits = new ArrayList<>();
        while(x>0){
        revdigits.add(x%10);
        x/=10;
        }
        ArrayList<Integer> digits = new ArrayList<>(revdigits);

        // Reverse the new list
        Collections.reverse(revdigits);

        for (int i = 0; i <digits.size() ; i++) {

            if(!revdigits.get(i).equals(digits.get(i))) {
               return isPalindrome = false;
            }}
             return isPalindrome= true;

    }}

 (solve  isPalindrome problem)
