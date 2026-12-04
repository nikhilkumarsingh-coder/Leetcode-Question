class Solution {
    public boolean isValid(String s) {
      Stack<Character> st=new Stack<>();
      for(char c: s.toCharArray()){
        if(c=='(' || c=='{' || c=='['){
            st.push(c);
            continue;
        }
        if(st.isEmpty()) return false;
        char tB=st.peek();
        if(c==')' && tB!='(') return false;
        if(c=='}' && tB!='{') return false;
        if(c==']' && tB!='[') return false;
        st.pop();
      }
      return st.isEmpty();
    }
}