class Solution {
    public int[][] merge(int[][] intervals) {
        

        //Step 1: Sort by starting value
        Arrays.sort(intervals, (a,b) -> a[0]-b[0]);

        //Step 2: Create result list
        List<int[]> ans=new ArrayList<>(); 

        //Step 3: Traverse intervals
        for(int[] interval:intervals){

            //If result is empty OR no overlap
            if(ans.isEmpty()||
            interval[0] > ans.get(ans.size()-1)[1]){
                ans.add(interval);
            }
            else{

                //Merge Overlapping intervals
                ans.get(ans.size()-1)[1] = Math.max(ans.get(ans.size()-1)[1], interval[1]);
                
            }
        }
        //Step 4: Convert ArrayList int 2D array
        return ans.toArray(new int[ans.size()][]);
    }
}