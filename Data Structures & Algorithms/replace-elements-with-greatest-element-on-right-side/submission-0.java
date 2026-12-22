class Solution {
    public int[] replaceElements(int[] arr) {

        for(int i = 1;i < arr.length;i++){
            arr[i-1] = maximum(arr,i);
        }
        arr[arr.length - 1] = -1;
        return arr;
    }
    static int maximum(int [] arr, int start ){
        int max = arr[start];

        for(int i = start ;i < arr.length;i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
}