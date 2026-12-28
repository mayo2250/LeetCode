class Solution {
    public int minDeletion(String s, int k) {

        char[] ch = s.toCharArray();
        Arrays.sort(ch);

        int n = ch.length;
        int count = 0;
        int res = 0;

        int[] freq = new int[n];

        for(int i = 0; i < n; i++) {
            if(i == 0 || ch[i] != ch[i-1]) {
                freq[count] = 1;
                count++;
            }
            else {
                freq[count-1]++;
            }
        }

        Arrays.sort(freq, 0, count);

        for(int i = 0; i < count-k; i++) {
            res += freq[i];
        }

        return res;
    }
}