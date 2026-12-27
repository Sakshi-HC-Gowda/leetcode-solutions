class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr=new boolean[101];

        //toggling
        for(int i=0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            //filp the bulbs state
            arr[bulb]=!arr[bulb];
        }
        //collecting the result
        List<Integer> res=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(arr[i]==true){
                res.add(i);
        }
        }
        return res;
    }
}