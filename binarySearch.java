
public class binarySearch {
    public static int binSer(int number[], int key){
        int start=0; 
        int end=number.length-1;
        while(start<=end){
            int mid=(start+end)/2;  
            if(number[mid]==key){//mid
                return mid;
            }
            if(number[mid]<key){//right
                start=mid+1;
            }else{             //left
                end=mid-1;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        int number[]={1,2,3,4,5,6,7,8,9,10};
        int key=7;
        System.out.println("index for key is:"+binSer(number, key));
    }
}
