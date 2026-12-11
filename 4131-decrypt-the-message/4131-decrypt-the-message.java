class Solution {
    public String decryptMessage(String s) {
        StringBuilder res = new StringBuilder();
        String[] arr = s.split(" ");
        for(int i = 0 ; i<arr.length ; i++){
            int idx = arr[i].lastIndexOf('#');
            String lt=arr[i].substring(0,idx);
            String num=arr[i].substring(idx+1);
            int ncrt = Integer.parseInt(num);
            int shift = ncrt%26;
            StringBuilder ans = new StringBuilder();
            for(char c : lt.toCharArray()){
                int val = (26+((c-'a')-shift))%26;
                ans.append((char)('a'+val));
            }
            res.append(ans);
            if(i!=arr.length-1)res.append(' ');
        }
        return res.toString();
    }
}