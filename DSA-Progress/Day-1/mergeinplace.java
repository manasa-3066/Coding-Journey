class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;  //1st array last place -valid    
        int j = n - 1;    //second array last place  
        int k = m + n - 1; //  last buffer place

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {   //comopares first array and second array element which is greater
                nums1[k] = nums1[i];     //store in last place,and decrement
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;  // move backwards
        }
        while (j >= 0) {
            nums1[k] = nums2[j];  //place  reamaining elements
            j--;
            k--;
        }
    }
}
