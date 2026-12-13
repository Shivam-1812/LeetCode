class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for(int i = 1; i < arr.length; i += 2) {

            char prevChar = arr[i -1];

            int digit = arr[i] - '0';

            char shiftedChar = (char)(prevChar + digit);

            arr[i] = shiftedChar;
        }
        return new String(arr);
    }
}