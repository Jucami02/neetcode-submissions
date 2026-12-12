class Solution {
    public boolean isPalindrome(String s) {
        boolean result = false;
        String cleanString =  s.replaceAll("[^a-zA-Z0-9]", "");

        String lower = cleanString.toLowerCase();
        if(lower.length() == 1 ||  lower.length() == 0){
            return true;

        }

        int j =  lower.length() - 1;
        int i = 0;
        while(j > i){
            if(lower.charAt(i) == lower.charAt(j)){
                j--;
                i++;
                result = true;
            }
            else{
                result = false;
                break;
            }
        }
        return result;
    }
}
