import java.util.Scanner;
 
public class problemX {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        long L1 = sc.nextLong();
        long R1 = sc.nextLong();
        long L2 = sc.nextLong();
        long R2 = sc.nextLong();
 
        long start = Math.max(L1, L2);
        long end = Math.min(R1, R2);
 
        if (start <= end) {
            System.out.println(start + " " + end);
        }
        else {
            System.out.println("-1");
        }
    }
}