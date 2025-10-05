import java.util.HashMap;

public class sommeDeDeuxEntiers {

    // solution naive
    public int[] twoSum1(int[] nums, int target){
        int n = nums.length;
        for(int i=0; i<n;i++){
            for(int j=i+1; j<n;j++){
                if(nums[i]+nums[j]==target){
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {-1,-1};
    }
    // TC : O(n^2)
    // SC : O(1)

    // solution optimale using hashmap
    public int[] twoSum2(int[] nums, int target){
        int n = nums.length;
        HashMap<Integer,Integer> hashMap = new HashMap<>();

        for(int i=0; i<n;i++){
            int diff = target-nums[i];
            if(hashMap.containsKey(diff)){
                return new int[] {i, hashMap.get(diff)};
            }else{
                hashMap.put(diff,i);
            }
        }
        return new int[] {-1,-1};
    }
    // TC : O(n)
    // SC : O(n)
}
