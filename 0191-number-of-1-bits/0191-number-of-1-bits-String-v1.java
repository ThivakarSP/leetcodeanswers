class Solution {
    public int hammingWeight(int n) {
        String binary = Integer.toBinaryString(n);

        int result = 0;

        for(char ch : binary.toCharArray()){
            if(ch == '1') result++;
        }

        return result;
    }
}