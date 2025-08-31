//estreme bruteforce -> we can sort and check i,i+1 it is more meaningful o(nlogn) time complexity

class Solution {
    public int findDuplicate(int[] nums) {
        int n=nums.length;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(nums[i]==nums[j])
                {
                    ans=nums[j];
                }
            }
        }
         return ans;
    }
}

//with extra space   o(n) space complexity
class Solution {
    public int findDuplicate(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = -1;  // initialize with -1 in case no duplicate found

        for (int arr : nums) {
            // count frequency of each number
            map.put(arr, map.getOrDefault(arr, 0) + 1);

            // if any number appears twice, that's the duplicate
            if (map.get(arr) == 2) {
                ans = arr;
                break; // we can stop early
            }
        }

        return ans;
    }

    //optimal approach  o(n) time complexity and o(1) space complexity
    //Floyd's Tortoise and Hare (Cycle Detection) algorithm
    class Solution {
    public int findDuplicate(int[] nums) {
        // Phase 1: Detect intersection
        int slow = nums[0];
        int fast = nums[0];
        
        do {
            slow = nums[slow];        // move 1 step
            fast = nums[nums[fast]];  // move 2 steps
        } while (slow != fast);

        // Phase 2: Find entrance to the cycle
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow; // or fast (both same here)
    }
}
