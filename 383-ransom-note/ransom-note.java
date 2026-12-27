
        class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        int[] arr = new int[26];

        // Count magazine characters
        for (int i = 0; i < magazine.length(); i++) {
            arr[magazine.charAt(i) - 'a']++;
        }

        // Use characters for ransomNote
        for (int i = 0; i < ransomNote.length(); i++) {
            char r = ransomNote.charAt(i);

            arr[r - 'a']--;

            if (arr[r - 'a'] < 0) {//if i want to match each and every then i will use == now i just want to check it contains or not
                return false;
            }
        }

        return true;
    }
}