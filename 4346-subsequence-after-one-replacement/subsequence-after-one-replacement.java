class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left , -1);
        Arrays.fill(right , -1);

        int j  = 0 ;
        for(int i = 0 ; i< n ;i++){
            while(j < m && t.charAt(j) != s.charAt(i)){
                j++;
            }

            if(j < m){
                left[i] = j;
                j++;
            }
            else{
                break;
            }
        }

        if(left[n-1] != -1){
            return true;
        }

        String[] abcd = {s , t};

        j = m -1;

        for(int i = n-1 ; i >= 0 ; i--){
            while(j >= 0 && t.charAt(j) != s.charAt(i)){
                j--;
            }

            if(j >= 0){
                right[i] = j;
                j--;
            }
            else{
                break;
            }
        }

        for(int i = 0 ; i < n ; i++){
            int leftBound = -1;
            if( i ==0 ){
                leftBound = -1;
            }
            else{
                if(left[i-1] == -1){
                    continue;
                }
                leftBound = left[i-1];
            }
        

        int rightBound;
        if(i == n-1){
            rightBound = m;
        }
        else{
            if(right[i+1] == -1){
                continue;
            }
            else{
                if(right[i+1] == -1){
                    continue;
                }
                rightBound = right[i+1];
            }
        }

        if(leftBound + 1 < rightBound){
            return true;
        }
        }

        return false;
    }
}