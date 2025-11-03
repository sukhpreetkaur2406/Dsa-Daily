public class Selectionsort{
    public static void main(String[]args){
        int a[]={3,2,55,33,8,1};
        int n =a.length;
        for (int i=0;i<n-1;i++){
            int midvalue=i;
            for(int j=i;j<n;j++){
                if(a[j]<a[midvalue]){
                  midvalue=j;

                    

                }
            }
                   int temp= a[i];
                    a[i]=a[midvalue];
                    a[midvalue]=temp;
        }
        for(int item:a){
            System.out.print(item+" ");
        }
    }
}