# -dcit201-assignment1-java-22468767
# DCIT 201 Assignment 1

**Name:** Joel Nii Nortey Adumuah
**Student ID:** 22468767
**Repository:** (add link after uploading to GitHub)

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Successful withdrawal: true
Transfer: true
Transfer to self: false
Transfer to null: false
More than balance: false
Over daily limit: false
PIN change, wrong old PIN: false
PIN change, bad new PIN: false
PIN change: true
Old PIN after change: false
Caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 500.00
```

### In my README
There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules first. There is no getPin() because the PIN is secret and the class only needs to check whether an entered PIN is correct. If balance were public, any code could set it to any amount, even a negative one, without a PIN, ignoring the daily limit and without counting a transaction.