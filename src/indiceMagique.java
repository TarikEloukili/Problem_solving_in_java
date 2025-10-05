public class indiceMagique {
    public static int magiqueLent(int[] array){
        int left = 0;
        int right = array.length-1;

        while(left<=right){
            int mid = (left+right)/2;
            if(array[mid]<mid){
                left = mid+1;
            }else if(array[mid]>mid){
                right=mid-1;
            }else{
                return mid;
            }
        }
        return -1;
    }
    // TC: O(log(n))
    // SC : O(1)

    public static void main(String[] args) {
        int[] array = new int[] {1,2,3,5,4,6,7,8,9,10};
        System.out.println(indiceMagique.magiqueLent(array));
    }
}
