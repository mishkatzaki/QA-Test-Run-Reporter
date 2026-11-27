package Finance;

public class Wallet {
      private final String id ;
private int balance ;
//public static int amount;

 public  Wallet(String id, int initialBalance){
this.id=id;
this.balance=initialBalance;
 }
// private void setBalance(){
// int balance ;
// }

 public int getBalance(){
     return balance;
}

public Boolean transferTo(Wallet target, int amount){
  if((amount <= 0 )|| ( amount > balance) || (target==null) || target==this )  {
      System.out.println("FAILED");
      return false;

    }else {
      target.balance+= amount;
      this.balance-=amount;
      System.out.println("SUCCESS");
      return true;
    }

//        - amount > source balance
//- target is null
//        - target is the same wallet as the source
//
}

}
//
//Final Session Challenge — Safe Wallet Transfer
//Difficulty: Easy+ | Topics: Encapsulation, Packages, final and Validation
//
//Problem Statement
//Two people have independent wallets. Money can move between them, but the total amount of money must stay the same after every successful transfer. Invalid transfers must leave BOTH wallets unchanged.
//
//Create a two-package Java application using these files:
//src/finance/model/Wallet.java
//src/finance/app/Main.java
//
//A Wallet has:
//        - private final String id
//- private int balance
//- a public constructor Wallet(String id, int initialBalance)
//- public getBalance()
//- public transferTo(Wallet target, int amount), returning boolean
//
//transferTo() must return false when:
//        - amount <= 0
//        - amount > source balance
//- target is null
//        - target is the same wallet as the source
//
//Otherwise, transfer exactly amount from source to target and return true.
//
//        In Main, create wallet A and wallet B. Make one transfer from A to B using t1, and then a second transfer from B to A using t2.
//
//        Input Format
//One line containing four space-separated integers:
//balanceA balanceB t1 t2
//
//Output Format
//Print exactly four lines:
//Transfer 1: <SUCCESS or FAILED>
//Transfer 2: <SUCCESS or FAILED>
//A: <balanceA>
//B: <balanceB>
//
//Constraints
//- 0 <= balanceA, balanceB <= 1000
//        - -1000 <= t1, t2 <= 1000
//
//Implementation Requirements
//- Use the exact package and file structure specified above.
//- Keep both balances private and never expose a public setBalance() method.
//        - Use two different Wallet objects with final IDs "A" and "B".
//        - Keep all transfers atomic: either both balances change correctly or neither changes.
//        - Main must use only public Wallet methods; it cannot access private fields.
//- Reject transferring a wallet to itself (even though Main does not request it).
//
//Sample Input 1
//        100 20 30 50
//
//Sample Output 1
//Transfer 1: SUCCESS
//Transfer 2: SUCCESS
//A: 120
//B: 0
//
//Sample Input 2
//        10 5 11 0
//
//Sample Output 2
//Transfer 1: FAILED
//Transfer 2: FAILED
//A: 10
//B: 5
//
