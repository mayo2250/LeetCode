class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        List<Integer> res= new ArrayList<>();
        int n= bulbs.size();
        int c=0;
        for(int i=0;i<(n-1);i++){
            if(bulbs.get(i)==bulbs.get(i+1)){
                c++;
            }else{
                if(c%2==0)
                res.add(bulbs.get(i));
                c=0;
            }
        }
        if(c%2==0) res.add(bulbs.get(n-1));
        return res;
    }
}