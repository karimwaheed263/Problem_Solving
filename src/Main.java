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