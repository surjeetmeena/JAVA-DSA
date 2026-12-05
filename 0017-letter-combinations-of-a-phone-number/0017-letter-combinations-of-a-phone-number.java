class Solution {
    static void solve(String digits,List<String>ans,StringBuilder output,int index,String[] mapping){
        if(index>=digits.length()){
            ans.add(output.toString());
            return;
        }
        int value=digits.charAt(index)-'0';
        String map=mapping[value];

        for(int i=0; i<map.length(); i++){
            output.append(map.charAt(i));
            solve(digits,ans,output,index+1,mapping);
            output.deleteCharAt(output.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        String [] mapping={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String>ans=new ArrayList<>();
        int index=0;
        StringBuilder output=new StringBuilder();
        solve(digits,ans,output,index,mapping);
        return ans;
    }
}