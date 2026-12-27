public class WalletTest {
  public static void main(String[] args) {
    MoMoWallet ama = new MoMoWallet("Ama Mensah", "0548729042", "4791");
    MoMoWallet james = new MoMoWallet("James Wiseman", "0243872901", "5798" );
  

  System.out.println("Valid deposit of 6000: " + ama.deposit(6000));
  System.out.println("Invalid deposit of -50: " + ama.deposit(-50));

  System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "9999"));
  System.out.println("Withdraw 500 with correct PIN: " + ama.withdraw(500, "4791"));

  System.out.println("Transfer 1000 from Ama to Kofi: " + ama.transfer(james, 1000, "4791"));
  
  System.out.println("Withdraw 10000 (more than balance): " + ama.withdraw(10000, "4791"));
 
  System.out.println("Withdraw 4000 (breaks daily limit): " + ama.withdraw(4000, "4791"));

  System.out.println("Chage PIN from 4791 to 0533: " + ama.changePin("4971", "0533"));
  System.out.println("Withdraw 100 with old PIN: " + ama.withdraw(100, "4791"));

  try {
    new MoMoWallet("Yaw Owusu", "12345", "1111");
    System.out.println("Invalid phone number was accepted");
  } catch (IllegalArgumentException e) {
    System.out.println("Invalid ohone number caught: " + e.getMessage());
  }

  System.out.println();
  System.out.println(ama);
  System.out.println(james);
  }
}


