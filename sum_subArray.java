import java.util.*;
public class sum_subArray{
public static void main(String[] args){
    Scanner obj=new Scanner(System.in);
    int n=obj.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=obj.nextInt();
    }
    int target=obj.nextInt();
    int count=0;
    for(int i=1;i<n;i++){
        int sum=0;
        for(int j=i+1;j<n;j++){
            sum+=arr[j];
            if(sum==target){
                System.out.println(i+","+j);
                count++;
                break;
            }
            }        }
       }
    }
}