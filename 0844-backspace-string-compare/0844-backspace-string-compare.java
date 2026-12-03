class Solution {
    public boolean backspaceCompare(String s, String t) {
        int a=s.length()-1,b=t.length()-1;
        int ss=0,st=0;
        while(a>=0 || b>=0){
            while(a>=0){
                if(s.charAt(a)=='#'){
                    ss++;a--;
                }else if(ss>0){
                    ss--;a--;
                }else break;
            }
            while(b>=0){
                if(t.charAt(b)=='#'){
                    st++;b--;
                }else if(st>0){
                    st--;b--;
                }else break;
            }
            if(a>=0 && b>=0){
                if(s.charAt(a)!=t.charAt(b)) return false;
            }else if(a>=0 || b>=0) return false;
            a--;b--;
        }
        return true;
    }
}