class Solution {
    public int nthUglyNumber(int n) {
        if(n==1)
            return 1;
        int i2=0,i3=0,i5=0;
        int count =1;
        int curr=0;
        //int[] res= new int[n];
       // res[0] = 1;
       List<Integer> res = new ArrayList<>();
       res.add(1);
        while(count<n){
            curr = Math.min(res.get(i2)*2,Math.min(res.get(i3)*3,res.get(i5)*5));
            count++;
            if(res.get(i2)*2 == curr)
                i2++;
             if(res.get(i3)*3 == curr)
                i3++;
             if(res.get(i5)*5 == curr)
                i5++;
            res.add(curr);
        }
        return res.get(count-1);
    }
}