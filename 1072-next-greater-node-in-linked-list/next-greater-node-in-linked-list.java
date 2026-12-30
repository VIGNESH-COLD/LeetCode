class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ListNode size = head;
        ListNode curr = head;
        int count = 0;
        while (size != null) {
            count++;
            size = size.next;
        }
        int[] res = new int[count];
        int index = 0;
        while (curr != null){
            ListNode temp = curr.next;
            while (temp != null){
                if (temp.val > curr.val) {
                    res[index] = temp.val;
                    break;
                }
                temp = temp.next;
            }
            index++;
            curr = curr.next;
        }
        return res;
    }
}