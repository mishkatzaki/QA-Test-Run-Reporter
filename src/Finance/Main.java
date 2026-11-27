package Finance;

import Inheratance.AutomationTask;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//
//
//        Scanner input = new Scanner(System.in);
//        System.out.println( "Please Enter Balance of A and Balance of B and one transfer from A to B  and second transfer from b to a using");
//        int BalanceA =input.nextInt();
//        int Balanceb =input.nextInt();
//        int t1 =input.nextInt()     ;
//        int t2 =input.nextInt();
//
//
//        Wallet A = new Wallet("Customer A",BalanceA);
//        Wallet B = new Wallet("Customer B", Balanceb);
//
//
//        System.out.print(" Taransfer 1 " ); A.transferTo(B,t1);
//        System.out.print(" Taransfer 2 " );  B.transferTo(A,t2);;
//        System.out.println(" A: " + A.getBalance());
//        System.out.println(" B: " + B.getBalance());
//

        AutomationTask auto = new AutomationTask("TC-42",0,0   );
        auto.details();
    }


    }
