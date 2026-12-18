import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Contains_Duplicate {
    public static void main(String[] args) {
        // Test case
        int[] nums = {1,2,3,1};
        System.out.println(containsDuplicate(nums));
    }
    //Optimal Approach with time complexity of O(n) and space complexity of O(n)
    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> s = new HashSet<>();//Creating a HashSet to store the elements of the array
        for (int num : nums) {
            if (s.contains(num) ) {//Checking if the element is already present in the HashSet
                return true;
            }
            s.add(num);//Adding the element to the HashSet
        }

        return false;
         }
    //Optimal Approach with time complexity of O(nlogn) and space complexity of O(1)
//    public static boolean containsDuplicate(int[] nums) {
//        Arrays.sort(nums);//Sorting the array in ascending order using Arrays.sort() method which uses Dual-Pivot Quicksort algorithm with average time complexity of O(nlogn)
//        for(int i=0;i<nums.length-1;i++){// extra -1 because we are comparing the current element with the next element
//            if(nums[i]==nums[i+1]){
//                return true;
//            }
//        }
//        return false;
//    }
    //Brute Force Approach with TLE on leetcode with time complexity of O(n^2) and space complexity of O(1)
//    public static boolean containsDuplicate(int[] nums) {
//        for(int i=0;i<nums.length;i++){
//            for(int j=i+1;j<nums.length;j++){
//                if(nums[i]==nums[j]){
//                    return true;
//                }
//            }
//        }
//        return false;
//    }
}
