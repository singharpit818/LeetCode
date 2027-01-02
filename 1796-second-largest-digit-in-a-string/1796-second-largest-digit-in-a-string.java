class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer>list = new TreeSet<>();
        for(char w : s.toCharArray()){
            if(Character.isDigit(w)){

                int n = w-'0';
                list.add(n);
            }
        }
    if(list.size()<2)return -1;
    
    return list.lower(list.last());    
    }
}