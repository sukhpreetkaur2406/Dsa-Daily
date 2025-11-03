public class Bubblesort{
    public static void main(String[]args){
        int a[]={3,2,55,33,8,1};
        int n =a.length;
        for (int i=0;i<n-1;i++){
            for(int j=0;j<n-1;j++){
                if(a[j]>a[j+1]){
                    int temp= a[j+1];
                    a[j+1]=a[j];
                    a[j]=temp;

                }
            }
        }
        for(int item:a){
            System.out.print(item+" ");
        }
    }
}