// // class Solution {
// //     public int subarraySum(int[] nums, int k) {
// //         int left = 0;
// //         int sum = 0;
// //         int count = 0;

// //         for (int right = 0; right < nums.length; right++) {
// //             sum += nums[right];

// //             while (sum > k) {
// //                 sum -= nums[left];
// //                 left++;
// //             }

// //             if (sum == k) {
// //                 count++;
// //             }
// //         }

// //         return count;
// //     }
// // }

// class Solution {
//     public int subarraySum(int[] nums, int k) {
//         int left=0;
//         int sum=0;
//         int count=0;

//         for(int right=0; right<nums.length; right++){
//             sum+=nums[right];
//             while(sum>k){
//                 sum-=nums[left];
//                 left++;
//             }
//             if(sum==k){
//                 count++;
//             }
//         }
//         return count;
//     }
// }


// // class Solution {
// //     public int subarraySum(int[] nums, int k) {
// //         int count = 0;

// //         // pick starting point
// //         for (int i = 0; i < nums.length; i++) {
// //             int sum = 0;

// //             // extend subarray
// //             for (int j = i; j < nums.length; j++) {
// //                 sum += nums[j];

// //                 if (sum == k) {
// //                     count++;
// //                 }
// //             }
// //         }

// //         return count;
// //     }
// // }


// // class Solution {
// //     public int subarraySum(int[] nums, int k) {
// //         HashMap<Integer,Integer> sumCountMap=new HashMap<>();
// //         sumCountMap.put(0,1);

// //         int result=0;
// //         int prefixSum=0;

// //         for(int i=0; i<nums.length; i++){
// //             prefixSum += nums[i]; 
// //             if(sumCountMap.containsKey(prefixSum-k)){
// //                 result+=sumCountMap.get(prefixSum-k);
// //             }
// //             sumCountMap.put(prefixSum,sumCountMap.getOrDefault(prefixSum,0)+1);
// //         }
// //         return result;
// //     }
// // }

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> sumCountMap=new HashMap<>();
        sumCountMap.put(0,1);
        int result=0;
        int prefixSum=0;

        for(int i=0; i<nums.length; i++){
            prefixSum+=nums[i];
            if(sumCountMap.containsKey(prefixSum-k)){
                result+=sumCountMap.get(prefixSum-k);
            }
            sumCountMap.put(prefixSum,sumCountMap.getOrDefault(prefixSum,0)+1);
        }
        return result;
    }
}