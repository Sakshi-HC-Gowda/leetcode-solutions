class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}
//         boolean[] bulb=new boolean[n];
//         int count=0;

//         for(int i=1;i<=n;i++){
//             for(int j=i-1;j<n;j=j+i){
//                 bulb[j]=!bulb[j];
//             }
//         }
//             for(int i=0;i<n;i++){
//                 if(bulb[i]==true){
//                     count++;
//                 }}
//        return count;
//     }
// }
