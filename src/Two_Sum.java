import java.util.HashMap;
import java.util.Map;

class Two_Sum {
    void main() {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Two_Sum twoSum = new Two_Sum();
        int[] result = usingHashMap(nums, target);
        System.out.println("Indices: " + result[0] + ", " + result[1]);
    }
    //Brute Force Approach with time complexity of O(n^2) and space complexity of O(1)
//    public int[] twoSum(int[] nums, int target) {
//        int[] targetIndices = new int [2];
//        for ( int i = 0; i < nums.length; i++ ){
//            for ( int j = i+1; j < nums.length; j++){ // to not check the same index again, we start j from i+1
//                if(nums[i] + nums[j] == target ){
//                    targetIndices[0]=i;
//                    targetIndices[1]=j;
//                    return targetIndices;
//                }
//            }
//        }
//        return new int[]{-1,-1};
//    }
    //Hash Map Approach with time complexity of O(n) and space complexity of O(n)
    static int[] usingHashMap(int[] nums, int target) {
            Map<Integer, Integer> m = new HashMap<>();// Map is a interface and HashMap is a class that implements the Map interface. It stores key-value pairs.
            for(int i=0;i<nums.length;i++){
                int required = target - nums[i];
                if(m.containsKey(required)){
                    return new int[] { m.get(required), i};// m.get(required) returns the index of the required number
                }
                m.put(nums[i],i);// put method is used to insert the key-value pair in the map. Here, nums[i] is the key and i is the value.
        }
        return new int[]{-1,-1};
    }
}