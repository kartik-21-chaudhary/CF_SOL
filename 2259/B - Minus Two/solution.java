import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        while (h-- > 0) {
            int n = sc.nextInt();
            int oddnumber =0;
            int evennumber1 =0;
            int evennumber2 =0;
            int j =0;
            while(j<n){
                int num = sc.nextInt();
                if(num%2!=0){
                    oddnumber++;
                }
                else if(num%4==0){
                    evennumber1++;
                }
                else{
                    evennumber2++;
                }
                j++;
            }
            int maxnumber = Math.max(oddnumber,Math.max(evennumber1,evennumber2));
            System.out.println(maxnumber);
        }
    }
}