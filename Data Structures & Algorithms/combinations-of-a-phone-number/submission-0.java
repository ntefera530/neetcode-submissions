class Solution {
    HashMap<Character, String> map;
    public List<String> letterCombinations(String digits) {

        List<String> out = new ArrayList<>();
        if(digits.length() == 0){
            return out;
        }

        map = new HashMap<>();
        setup();

        dfs(out, digits, 0, "");

        return out;
    }

    public void dfs(List<String> out, String digits, int index, String rep){

        if(rep.length() == digits.length()){
            out.add(rep);
            return;
        }        
        if(index >= digits.length()){
            return;
        }

        String letters = map.get(digits.charAt(index));
        //System.out.println(letters);
        int length = letters.length();
        StringBuilder sb = new StringBuilder(rep);
        
        for(int i = 0; i < length; i++){

            sb.append(letters.charAt(i));
            dfs(out, digits, index + 1, sb.toString());
            sb.deleteCharAt(sb.length() - 1);
            //String rep = rep.substring(0, rep.length() - 1); 
            //rep = rep2;//dfs(out, digits, index + 1, rep2);
        }

    }

    public void setup(){
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");
    }
}
