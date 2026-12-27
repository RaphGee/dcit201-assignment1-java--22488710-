# dcit201-assignment1-java--22488710-
# DCIT 201 Assignment 1 (Java)
Agyemang Raphael Duah
22488710
https://github.com/RaphGee/dcit201-assignment1-java--22488710

## How to run

Java 16 or newer is needed. Open a terminal in the repository folder, then follow the commands for each question. To go back after a question, type `cd ..`.

### Question 1: MoMo Wallet

```
cd Q1
javac *.java
java WalletTest
```

Output:

```
Valid deposit of 6000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500 with correct PIN: true
Transfer 1000 from Ama to Kofi: true
Withdraw 10000 (more than balance): false
Withdraw 4000 (breaks daily limit): false
Change PIN from 1234 to 5678: true
Withdraw 100 with old PIN: false
Invalid phone number caught: Phone number must be ten digits and must also start from 0.

Ama Mensah (024****567): GHS 4500.00
Kofi Boateng (055****567): GHS 1000.00
```

### Question 2: Transport Fares

```
cd Q2
javac *.java
java VehicleTest
```

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 60.00

Reg: GW-3456-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00

```

### Question 3: Staff Payroll

```
cd Q3
javac *.java
java PayrollTest
```

Output:

```
S001 | Ama Mensah | Salaried | GHS 5000.00
Ama Mensah is on a fixed amount.

H002 | Kofi Boateng | Hourly | GHS 3500.00
Kofi Boateng worked 170.0 hours.

C003 | Esi Owusu | Commission | GHS 3500.00
Esi Owusu sold goods worth GHS 30000.00.

I004 | Yaw Asante | Intern | GHS 1200.00
Yaw Asante is on a fixed amount.

Total payroll: GHS 13200.00
Default bonus for Ama Mensah: GHS 500.00
15% bonus for Ama Mensah: GHS 750.00
```

### Question 4: Notifications

```
cd Q4
javac *.java
java NotificationTest
```

Output:

```
SMS to 0241234567: Lectures start on Monday. (Cost: GHS 0.05)
Email to ama@st.ug.edu.gh: Your exam timetable has been r... (Cost: GHS 0.00)
Push to tok_ab12cd34: New notice from the faculty. (Cost: GHS 0.00)
FAILED: invalid SMS recipient: 12345
SMS to 0551234567: Reminder: register your course... (Cost: GHS 0.10)
Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-11 08:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-11 08:00
SMS to 0551234567 scheduled for 2027-01-11 08:00
```

## "In your README" answers
Q1
The class has no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check each request first. A setter would let other code put in any amount and skip those checks.

There is no getPin() because the PIN is secret. If other code could read it, it could use it to withdraw or transfer money, or to change the PIN. The class only needs to check whether a PIN entered is correct.

If balance were public, any part of the program could write something like wallet.balance = 1000000; or wallet.balance = -500;. This would create money without a deposit, or remove it without a PIN. It would also bypass the daily limit and leave the transaction count unchanged, so the wallet's records would no longer be accurate. Keeping the field private is called encapsulation.


Q2
**Compiler error:**
```
Taxi.java:24: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation:** getRegistrationNumber() is declared final in Vehicle, so no subclass can override it. This ensures every vehicle returns the registration number it was created with, and a subclass cannot replace it with a different value.


Q3 
Compile-time polymorphism is shown by method overloading in Payroll. There are two methods called calculateBonus: calculateBonus(Employee e) and calculateBonus(Employee e, double percent). The compiler decides which one to call from the arguments given.

Run-time polymorphism is shown by method overriding. HourlyEmployee and CommissionEmployee override calculatePay() and getRole(), and Intern overrides getRole(). When totalPayroll() calls e.calculatePay(), or toString() calls getRole(), Java chooses the version while the program is running.

Each employee prints the correct role even though the array type is Employee[] because the array holds references to objects of different classes. The type Employee determines which methods the compiler allows us to call, but the actual class of each object determines which overridden method runs. For example, the element holding an Intern object runs Intern's getRole() and prints "Intern". This is called dynamic method dispatch.


Q4
Compiler error:

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^

```

**Explanation:**
Notification is declared abstract, so no object can be created directly from it. Its methods getChannel(), isValidRecipient() and getCost() have no body, so only a subclass that implements them, such as SmsNotification, can be instantiated.

**Why Notification is an abstract class:** 
All notifications share data (recipient and message), a constructor, getters and the same send() method. An abstract class can hold this shared code and still leave the channel-specific methods for subclasses to write.

**Why Schedulable is an interface:**
It describes an ability that only some notifications have. SMS and email can be scheduled, but push notifications cannot. An interface lets a class add that ability while still extending Notification, since a Java class can extend only one class but can implement interfaces.

## Use of AI tools
I used Claude AI in certain instances where I forgot some small details, like how to call methods, and some bugs bugs too were very hard to identify, So I used claude to help me out with some bug identifications
