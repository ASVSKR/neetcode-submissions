class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> fm = new HashMap<>();
        List<Integer>[] fl = new ArrayList[nums.length + 1];
        for(int num: nums){
            fm.merge(num, 1 , Integer::sum);
        }

        for (Map.Entry<Integer, Integer> fme : fm.entrySet()){
            if (fl[fme.getValue()] == null) {
                fl[fme.getValue()] = new ArrayList<>();
            } 
            fl[fme.getValue()].add(fme.getKey());
         
        }

        int[] arr = new int[k];
        int idx = 0;

        for (int i = fl.length - 1 ; i >= 0 ; i--){
            if ( fl[i] != null ) {
                for (int j : fl[i]) {
                    arr[idx] = j;
                    idx++;
                    if (idx == k) return arr;
                }
            }
        }
        return new int[]{1};
    }
}
