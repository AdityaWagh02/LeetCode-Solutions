class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        
    HashMap<Integer, Integer> map= new HashMap<>();
    //Part1 I  store  here the key=number, val= no.of count 
    for( int i=0;i<arr1.length;i++){
        int x=arr1[i];
        if(!map.containsKey(x)){
            map.put(x,1 ); //why 1? - count at least 1
        }
        else{
            map.put(x,map.get(x)+1 );
        }
    }


    //part 2
    int result[]= new int[arr1.length];
    int idx=0;
    for( int i=0;i<arr2.length;i++){
    int val=arr2[i];
    int count=map.get(val);

    for( int j=0;j<count;j++){
        result[idx]=val;
        idx++;
    }

    map.remove(val);
    }


 // Part 3: leftovers in ascending order
        for (int num = 0; num <= 1000; num++) {
            if (map.containsKey(num)) {
                int count = map.get(num);
                for (int k = 0; k < count; k++) {
                    result[idx] = num;
                    idx++;
                }
            }
        }
    return result;
    }
}