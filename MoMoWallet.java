class MoMoWallet {
  private String ownerName;
  private final String phoneNumber;
  private String pin;
  private double balance;
  private double withdrawnToday;
  private int transactionCount;
  public static final double DAILY_LIMIT = 5000.0;

 public MoMoWallet(String ownerName, String phoneNumber, String pin ){
  this.ownerName = ownerName;

 if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
    throw new IllegalArgumentException("Phone number must be ten digits and must also start from 0.");
  }
  this.phoneNumber = phoneNumber;

 if (pin == null || !pin.matches("[0-9]{4}")) {
    throw new IllegalArgumentException("Pin must be exactly 4 digits.");
 } 
 this.pin = pin;

  this.balance = 0.0;
  this.withdrawnToday = 0;
  this.transactionCount = 0;
 }

 private static boolean isValidPin(String pin) {
  return pin != null && pin.matches("[0-9]{4}");
 }

 public boolean deposit(double amount) {
  if (!(amount > 0) || Double.isInfinite(amount)) {
   return false;
  }

  balance += amount;
  transactionCount++;
  return true;
 }

 public boolean withdraw(double amount, String pin) {
   if (!this.pin.equals(pin)) {
      return false;
   }
   if (!(amount > 0) || amount > balance) {
      return false;
   }
   if (amount + withdrawnToday > DAILY_LIMIT) {
      return false;
   }
   balance -= amount;
   withdrawnToday += amount;
   transactionCount++;
   return true;
 }

 public boolean transfer(MoMoWallet to, double amount, String pin) {
   if (to == null || to == this) {
      return false;
   }
   if (!withdraw(amount, pin)) {
      return false;
   }
   return to.deposit(amount);
 }

 public boolean changePin(String oldPin, String newPin) {
   if (!pin.equals(oldPin) || !isValidPin(newPin)) {
      return false;
   }
   pin = newPin;
   return true;
 }

 public String getOwnerName() {
   return ownerName;
 }

 public String getPhoneNumber() {
   return phoneNumber;
 }

 public double getBalance() {
   return balance;
 }

 public int getTransactionCount() {
   return transactionCount;
 }

 public String getMaskedPhone() {
   return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
 }

 @Override
 public String toString() {
   return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
 }
}
