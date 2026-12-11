class Solution {

    public String encode(List<String> strs) {
        StringBuilder fullString = new StringBuilder();

        for(String word : strs){
            fullString.append(word.length() + "#" + word);
        }

        return fullString.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        for(int i = 0; i < str.length(); i++){
            int j = i;
            while(str.charAt(j) != '#'){
                j++;
            }

            int length = Integer.parseInt(str.substring(i, j));

            int start = j+1;
            int end   = start + length;

            list.add(str.substring(start, end));

            i = end -1;
            
        }

        return list;
    }
}
