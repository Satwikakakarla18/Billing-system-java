import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        double total=0,tax,finalAmount;
        System.out.println("===== SIMPLE BILLING SYSTEM =====");
        System.out.print("Enter number of items: ");
        n=sc.nextInt();
        String[] itemName=new String[n];
        int[] quantity=new int[n];
        double[] price=new double[n];
        double[] amount=new double[n];
        for(int i=0;i<n;i++){
            System.out.println("\nItem "+(i+1));
            System.out.print("Enter item name: ");
            itemName[i]=sc.next();
            System.out.print("Enter quantity: ");
            quantity[i]=sc.nextInt();
            System.out.print("Enter price per item: ");
            price[i]=sc.nextDouble();
            amount[i]=quantity[i]*price[i];
            total=total+amount[i];
        }
        tax=total*0.05;
        finalAmount=total+tax;
        System.out.println("\n========= BILL =========");
        System.out.printf("%-10s %-10s %-10s %-10s\n","Item","Qty","Price","Amount");
        for(int i=0;i<n;i++){
            System.out.printf("%-10s %-10d %-10.2f %-10.2f\n",itemName[i],quantity[i],price[i],amount[i]);
        }
        System.out.println("-------------------------------");
        System.out.printf("Total Amount : %.2f\n",total);
        System.out.printf("Tax (5%%)     : %.2f\n",tax);
        System.out.printf("Final Bill   : %.2f\n",finalAmount);
        System.out.println("===============================");
        sc.close();
    }
}