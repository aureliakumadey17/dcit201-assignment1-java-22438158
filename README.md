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
### Class Hierarchy
 '''        Vehicle
            |
     Trotro,Taxi,IntercityBus
                        |
                      VipBus(inherits from IntercityBus)
'''

I attempted to override the getRegistrationNumber() method in the Taxi class using:

@Override
public String getRegistrationNumber() {
    return "Taxi Registration";
}

### Compiler Error

When I compiled the Java files, the compiler produced this error:

Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber(){
                  ^
  overridden method is final
1 error

### Explanation

The error occurred because the getRegistrationNumber() method in the Vehicle class was declared using the final keyword.

In Java, a method declared as final cannot be overridden by a subclass. Therefore, the Taxi class cannot provide its own implementation of this method and must use the original implementation from the Vehicle parent class.
