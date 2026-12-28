# DCIT 201 Assignment 1

**Full Name:** Kumadey Aurelia Esenam  
**Student ID:** 22438158  
**Repository Link:** https://github.com/aureliakumadey17/dcit201-assignment1-java-22438158

---

## Q1: Encapsulation

### How to Run

```bash
cd Documents\DCIT201\dcit201-assignment1-java-22438158
cd q1-encapsulation
javac MoMoWallet.java WalletTest.java
java WalletTest
```

### Output

```text
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal:false
Successful withdrawal:true
Successful transfer: true
Insufficient balance: false
Daily limit exceeded:false
PIN changed: true
Invalid phone number!

Final Wallet Details:
Aurelia Ashfield Bronzy (024****567): GHS 8000.00
Kofi Annumbra (055****543): GHS 1000.00
```

### Why MoMoWallet Has No setBalance() or getPin()

The `MoMoWallet` class does not have a `setBalance()` method because the balance should only be changed through controlled methods such as `deposit()`, `withdraw()` and `transfer()`. This ensures that every transaction cannot be accessed by others.

It also does not have a `getPin()` method because the PIN is private and should not be exposed to other classes.

If the balance were public, other classes could change it directly without making a deposit or withdrawal. This could lead to incorrect balances and changes without the user's knowledge. Encapsulation protects the wallet's data and ensures that changes are made through the approved methods only.

## Q2: Inheritance 

### How to run
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```
### Output
 ```text
 Registration Number: GR-1111-24, Capacity: 30
Fare: GHS 40.00
Registration Number: GR-2222-24, Capacity: 15, Route: Tema - Sowutom
Fare: GHS 31.00
Registration Number: GR-3333-24, Capacity: 4, Air Conditioned: true
Fare: GHS 45.60
Registration Number: GR-4444-24, Capacity: 50, Company: STC
Fare: GHS 50.00
Registration Number: GR-5555-24, Capacity: 45, Company: VIP, WiFi: true
Fare: GHS 90.00
```

### Class Hierarchy
 ```   
 Vehicle
            |
     Trotro,Taxi,IntercityBus
                        |
                      VipBus(inherits from IntercityBus)
```

I attempted to override the getRegistrationNumber() method in the Taxi class using:
```
@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}
```

### Compiler Error

When I compiled the Java files, the compiler produced this error:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error
```

### Explanation

The error occurred because the getRegistrationNumber() method in the Vehicle class was declared using the final keyword.

In Java, a method declared as final cannot be overridden by a subclass. Therefore, the Taxi class cannot provide its own implementation of this method and must use the original implementation from the Vehicle parent class.

## Question 3: Polymorphism

### How to run
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```
### Output
 ```text
 Staff ID: S001, Name: Aurelia Kumadey, Role: Salaried, Pay: GHS 3000.0
Staff ID: S002, Name: Jeho Asante, Role: Hourly, Pay: GHS 3500.0
Staff ID: S003, Name: Esi Otubea Blay, Role: Commission, Pay: GHS 2500.0
Staff ID: S100, Name: Yawala Teng, Role: Intern, Pay: GHS 1200.0

Total Payroll: GHS 10200.0
10% Bonus: GHS 300.0
15% Bonus: GHS 450.0

Aurelia Kumadey is on a fixed amount.
Jeho Asante worked 170.0 hours.
Esi Otubea Blay made sales of GHS 10000.0
Yawala Teng is on a fixed amount.
```

Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions: one accepts an Employee object and calculates a 10% bonus and the other accepts an Employee object and a percentage to calculate a bonus based on the specific rate. The compiler determines which method to call based on the arguments provided.

Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding. The HourlyEmployee and CommissionEmployee classes override the calculatePay() and getRole() methods inherited from the Employee class. The Intern class overrides the getRole() method.

## Why Each Employee Displays the Correct Role

Although the array is declared as Employee[], it stores objects of different subclasses, including HourlyEmployee, CommissionEmployee and Intern. When toString() is called, it calls getRole() and calculatePay(). Java uses the actual object type at run time to determine which overridden methods to execute. This allows each employee to display the correct role and calculate the appropriate pay.

## Question 4: Abstraction

### How to run
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```
### Output
 ```text
 Channel: SMS, Recipient: 0241411553, Message: Hello, this is a new text., Cost: GHS 0.05
Channel: SMS, Recipient: 0241411553, Message: This is a long SMS message tha..., Cost: GHS 0.1
Channel: Email, Recipient: jaquansah@gmail.com, Message: Your package will be delivered..., Cost: GHS 0.0
Channel: Push Notification, Recipient: tok_411553818, Message: You have a new notification., Cost: GHS 0.0
Failed! Invalid recipient!
Total Cost: GHS 0.15000000000000002
SMS scheduled for 2026-12-28 10:00
SMS scheduled for 2026-12-28 10:00
Email scheduled for 2026-12-28 10:00
 ```

**1. Attempting to Instantiate the Abstract Class**

When I tried to create an object of the `Notification` class using:

```java
Notification notification = new Notification("0241234567", "Hello");
```

Java produced the following compilation error:

```text
Notification is abstract; cannot be instantiated
```

This happened because abstract classes cannot be used to create objects directly. They are inherited by subclasses.

**2. Why Notification Is an Abstract Class**

`Notification` is an abstract class because it contains common attributes and methods shared by SMS, Email and Push notifications. It also declares abstract methods that each subclass must implement differently.

**3. Why Schedulable Is an Interface**

`Schedulable` is an interface because it defines a scheduling ability that can be implemented by different notification classes. SMS and Email implement this interface, while Push does not because it is not required to support scheduling.

## AI Use Declaration
AI tools were used to understand concepts and compile this README.
I acknowledge the use of ChatGPT as an AI tool to assist with understanding Java programming concepts, debugging errors and improving my understanding of the assignment requirements. All code was typed, reviewed and tested by me to ensure that it works as intended.
