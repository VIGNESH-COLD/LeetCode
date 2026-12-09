class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        int count = 0;
        String[] arr = text.split(" ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < brokenLetters.length(); j++) {
                if (arr[i].contains(String.valueOf(brokenLetters.charAt(j)))) {
                    count++;
                    break;
                }
            }
        }
        return arr.length - count;
    }
}