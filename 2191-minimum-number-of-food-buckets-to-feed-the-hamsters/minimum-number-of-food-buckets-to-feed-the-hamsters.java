class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int cnt = 0;
        if(n==1 && hamsters.charAt(0)=='.') return 0;
        if(n==1){
            return -1;
        }
        
        // check for 3 consective
        for (char ch : hamsters.toCharArray()) {
            if (ch == 'H') {
                cnt++;
                if (cnt >= 3) {
                    return -1;
                }
            } else {
                cnt = 0;
            }
        }

        char[] str = hamsters.toCharArray();
        //main code
        cnt = 0;

        for (int i = 0; i < str.length; i++) {
            if (str[i] == '.' || str[i] == 'F') {
                continue;
            }

            if (i == 0 && str[i] == 'H') {
                if (str[i + 1] == 'F') {
                    continue;
                } else if (str[i + 1] == '.') {
                    str[i + 1] = 'F';
                    cnt++;
                    continue;
                } else {
                    return -1;
                }
            }

            if (i == str.length - 1 && str[i] == 'H') {
                if (str[i - 1] == 'F') {
                    continue;
                    
                } else if (str[i - 1] == '.') {
                    str[i - 1] = 'F';
                    cnt++;
                    continue;
                } else {
                    return -1;
                }
            }

            if (str[i] == 'H') {
                if (str[i + 1] == 'F')
                    continue;
                if (str[i - 1] == 'F')
                    continue;

                if (str[i + 1] == '.') {
                    str[i + 1] = 'F';
                    cnt++;
                } else {
                    str[i - 1] = 'F';
                    cnt++;
                }
            }

        }
        return cnt;
    }
}