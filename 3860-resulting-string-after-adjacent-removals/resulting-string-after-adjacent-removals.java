class Solution {
    public boolean isNext(char a, char b) {
        return Math.abs(a - b) == 1 || Math.abs(a - b) == 25;
    }

    public String resultingString(String s) {
        int n = s.length();
        Stack<Character> st = new Stack<>();

        //main logic
        for (char ch : s.toCharArray()) {

            // while (!st.isEmpty() && isNext(ch, st.peek())) {
            //     st.pop();
            // }

            if(!st.isEmpty() && isNext(ch, st.peek())){
                st.pop();
                continue;
            }

            st.push(ch);

        }

        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        sb.reverse();
        return sb.toString();
    }
}