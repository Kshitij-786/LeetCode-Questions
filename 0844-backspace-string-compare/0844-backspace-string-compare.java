class Solution {
  
        public boolean backspaceCompare(String s, String t) {
        Stack<Character> Stack_T = new Stack<>();
        Stack<Character> Stack_S = new Stack<>();
        for (int i = 0; i < s.length(); i++) 
        {
            char c = s.charAt(i);
            if (c == '#' && !Stack_S.isEmpty())
                Stack_S.pop();
            else if (c != '#')
                Stack_S.push(c);
        }
        for (int i = 0; i < t.length(); i++) 
        {
            char c = t.charAt(i);
            if (c == '#' && !Stack_T.isEmpty())
                Stack_T.pop();
            else if (c != '#')
                Stack_T.push(c);
        }
        return Stack_S.equals(Stack_T);
    }
}//