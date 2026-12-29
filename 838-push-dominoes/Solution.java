class Solution {
    public String pushDominoes(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();

        char prev = 'L';
        int i = 0;

        while(i < n){
            if(s.charAt(i) != '.'){
                prev = s.charAt(i);
                sb.append(prev);
                i++;
                continue;
            }

            int j = i;
            while(j < n && s.charAt(j) == '.'){
                j++;
            }

            char next = (j == n) ? 'R' : s.charAt(j);
            while(i < j){
                if(prev == next){
                    sb.append(prev);
                }
                else if(prev == 'L' && next == 'R'){
                    sb.append('.');
                }
                else if(prev == 'R' && next == 'L'){
                    int left = i - (sb.length() - 1);
                    int right = j - i;
                    int k = i;
                    while(k >= 0 && s.charAt(k) == '.') k--;
                    left = i - k;

                    if(left < right) sb.append('R');
                    else if(left > right) sb.append('L');
                    else sb.append('.');
                }

                i++;
            }
        }

        return sb.toString();
    }
}