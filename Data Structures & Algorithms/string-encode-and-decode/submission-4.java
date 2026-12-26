class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str: strs) {
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        int n = str.length();
        int i = 0, j = 0;
        List<String> result = new ArrayList<>();
        while(j < n) {
            while(j < n && str.charAt(j) != '#') {
                j++;
            }
            int size = Integer.parseInt(str.substring(i, j));
            j++;
            result.add(str.substring(j, j + size));
            j = j + size;
            i = j;
        }
        return result;
    }
}
