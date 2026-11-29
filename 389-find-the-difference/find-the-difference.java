class Solution {
    public char findTheDifference(String s, String t) {
        StringBuilder newS = new StringBuilder(s);
        StringBuilder newT = new StringBuilder(t);

        int i = 0;

        while(i < newS.length()){
            boolean matched = false;
            for(int j = 0; j < newT.length(); j++){
                if(newS.charAt(i) == newT.charAt(j)){
                    newS.deleteCharAt(i);
                    newT.deleteCharAt(j);
                    matched = true;
                    break;
                }
            }
            if(!matched) i++;
        }
        char ans = newT.charAt(0);
        return ans;
    }
}