class Solution {
    public int[] getSneakyNumbers(int[] nums) {
    int arr[] = new int[101];
    for(int i = 0; i < nums.length; i++)
    {
        //here i count of frequency 
        arr[ nums[i] ] = arr[ nums[i] ] + 1;
    }    

    int arr1[] = new int[2];
    int k = 0;
    for(int i = 0; i < arr.length; i++)
    {
        // here i add who has count 2
        if(arr[i] == 2)
        {
            arr1[k] = i;
            k++;
        }
    }     

    return arr1;

    }
}