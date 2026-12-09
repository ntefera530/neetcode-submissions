class Solution {

    public String encode(List<String> strs) {
        StringBuilder encode = new StringBuilder();

        for(String str : strs){
            int length = str.length();
            String l = String.valueOf(length);
            encode.append(l);
            encode.append("#");
            encode.append(str);
        }

        return encode.toString();
    }

    public List<String> decode(String str) {
        List<String> out = new ArrayList<>();
        int l = 0; 
        int r = 0;

        // 5#Hell0 5#World
        // 0123456789
        while(r < str.length()){

            if(str.charAt(r) == '#'){
                int length = Integer.parseInt(str.substring(l, r));
                String word = str.substring(r + 1, r + length + 1);
                out.add(word);
                l = r + length + 1;
                r = l;
            }
            else{
                r++;
            }

            
        }
        return out;
    }
}
