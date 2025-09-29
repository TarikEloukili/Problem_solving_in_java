public class fusionListesChaineesTriees {
    static class ListNode {
        int val;
        ListNode next;

        public ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }


    public ListNode MergeTwoListNodes(ListNode l1, ListNode l2){
        if (l1==null) return l2;
        if (l2==null) return l1;

        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        while (l1!=null && l2!=null){

            if(l1.val<l2.val){
                cur.next= l1;
                l1= l1.next;
            }
            else{
                cur.next= l2;
                l2= l2.next;
            }

            cur= cur.next;
        }

        if (l1!=null) cur.next= l1;
        if (l2!=null) cur.next= l2;


        return dummy.next;
    }}

// complexite temporelle: O(m+n)
// Complexite spatiale: O(1)
