class Solution {
    public List<Integer> majorityElement(int[] arr) {
        List<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();
        
        for(int i = 0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        for(int key : map.keySet()){
            if(map.get(key) > arr.length/3){
                list.add(key);
            }
        }
        return list;
    }
}