# DCIT 201 Assignment 1: OOP Principles in Java

**Name:** Hafiz Abdul Rahman
**Student ID:** 22478400
**Repository:** https://github.com/Poundsterling1/dcit201-assignment1-java-22478400

Requires JDK 16 or newer. Start each set of commands from the top folder of the repository.

## Question 1: Encapsulation

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws 1000 (more than balance): false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12 (too short): false
Change PIN to 5678: true
Withdraw 50 with old PIN: false
Withdraw 50 with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 7150.00
Kofi Boateng (055****543): GHS 300.00
```

### In your README

There is no `setBalance()` because the balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. A setter would let any code set any amount and skip the PIN, the funds check and the daily limit. There is no `getPin()` because no outside code needs to read the PIN. The wallet compares it itself. A getter would let any code read the PIN and then withdraw money.

If `balance` were public, code could write `wallet.balance = 1000000;` or make it negative. No rule would be checked and no transaction would be counted, so the records could not be trusted.

## Question 2: Inheritance

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 42.00
Reg: GW-2468-22 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 35.00
Reg: AS-9012-25 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GE-3456-26 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Class hierarchy

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

The method is declared `final` in `Vehicle`, so no subclass may override it. This guarantees that every vehicle reports the registration number it was created with.

## Question 3: Polymorphism

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
S001 | Akosua Owusu | Salaried | GHS 4500.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Asante | Commission | GHS 3500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 12700.00
Default bonus for Akosua Owusu: GHS 450.00
15% bonus for Akosua Owusu: GHS 675.00
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold GHS 30000.00
Kwame Ofori is on a fixed amount
H005 | Adjoa Sarpong | Hourly | GHS 3200.00
```

### In your README

**Compile-time polymorphism** is the two overloaded `calculateBonus` methods in `Payroll`. The compiler picks one from the arguments in the call.

**Run-time polymorphism** is the overriding of `calculatePay()` and `getRole()`. It is used when `toString()` and `totalPayroll()` call these methods on the elements of the `Employee[]` array.

Each employee prints the correct role because Java chooses an overridden method from the actual class of the object at run time, not from the type of the variable. The array type `Employee` only decides which methods may be called.

## Question 4: Abstraction

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Lab moved to Friday. (cost GHS 0.05)
SMS to 0559876543: Reminder: Reminder: Reminder: ... (cost GHS 0.10)
Email to student@st.ug.edu.gh: Your DCIT 201 results are now ... (cost GHS 0.00)
FAILED: invalid Email recipient: student.ug.edu
Push to tok_abc12345: New notice posted. (cost GHS 0.00)
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-11 09:00
SMS to 0559876543 scheduled for 2027-01-11 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-11 09:00
```

### new Notification(...) in main

```
NotificationTest.java:4: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("a", "b");
                         ^
1 error
```

`Notification` is abstract. It has methods with no body (`getChannel`, `isValidRecipient`, `getCost`), so Java does not allow an object of it to be created.

### Abstract class or interface

`Notification` is an abstract class because all notifications share state (recipient and message) and code (the getters and `send()`). A class can hold these fields and a constructor, which an interface cannot do. `Schedulable` is an interface because it describes an extra ability that only some notifications have. SMS and email can be scheduled but push cannot, and a class can implement an interface while still extending `Notification`.

## Use of AI

I used Claude (an AI tool made by Anthropic). Claude wrote the Java code, the test programs and the first draft of this README, and ran the programs to produce the output shown.
