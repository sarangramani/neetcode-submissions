class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        ArrayList<String> schar = new ArrayList<>(Arrays.asList(s.split("")));

        ArrayList<String> tchar = new ArrayList<>(Arrays.asList(t.split("")));

       Collections.sort(schar);
       Collections.sort(tchar);

       return schar.equals(tchar);
    }
}
