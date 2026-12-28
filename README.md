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


## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 21.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00
Reg: GW-3456-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 165.00
```

### In your README

Class hierarchy:
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error when overriding getRegistrationNumber() in Taxi:
```
(paste your error here)
```

Explanation: getRegistrationNumber() is declared final in Vehicle, which means no subclass can override it. Taxi tried to replace it, so the compiler refused. This ensures every vehicle returns its registration number the same way.


## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Ama Owusu | Salaried | GHS 3000.00
H001 | Kwame Asante | Hourly | GHS 3500.00
C001 | Esi Boateng | Commission | GHS 2500.00
I001 | Yaw Mensah | Intern | GHS 1200.00
Total payroll: GHS 10200.0
Default bonus: GHS 350.0
15% bonus: GHS 525.0
Ama Owusu is on a fixed amount
Kwame Asante worked 170.0 hours
Esi Boateng sold GHS 20000.0
Yaw Mensah is on a fixed amount
```

### In my README
Compile-time polymorphism is shown by the two calculateBonus methods in Payroll. They have the same name but different parameters, so the compiler chooses which one to use. Run-time polymorphism is shown by the subclasses overriding calculatePay() and getRole(). The array type is Employee[], but each element is still its own kind of object, so Java runs that object's version of the method while the program is running.