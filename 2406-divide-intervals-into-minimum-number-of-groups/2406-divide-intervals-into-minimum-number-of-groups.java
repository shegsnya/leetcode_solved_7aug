class Solution {
    public int minGroups(int[][] intervals) {
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        int k=0;
        while(k<intervals.length){
            for(int l=0;l<=1;l++){
                if(l==0){
                left.add(intervals[k][0]);
            }
            else{
                right.add(intervals[k][1]);
            }
            }

       k+=1; }
       Collections.sort(left);
       Collections.sort(right);
       int i =0;int j=0;
       int c=0;int maxc=0;
        while(i<left.size()&& j<right.size()){
            if(left.get(i)<=right.get(j) && j <=right.size()){
                c++;
                i=i+1;
            }
            else{
                c=c-1;
                j=j+1;
            }
            maxc=Math.max(maxc,c);
     }
    return maxc;

    
    }
}