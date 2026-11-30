**A. Consider the following schema**

**Employee2 (emp\_id, name, salary, designation)**

**Execute the following queries:**



mysql> CREATE DATABASE company;

Query OK, 1 row affected (0.15 sec)



mysql> USE company;

Database changed

mysql> CREATE TABLE Employee2(emp\_id INT, name VARCHAR(20), salary INT, designation VARCHAR(20));

Query OK, 0 rows affected (0.21 sec)





**1) Insert at least 10 records with meaningful data.**

mysql> INSERT INTO Employee2 VALUES (21, "Shubham", 45000, "Manager"), (27, "Sakshi", 55000, "WebDeveloper"), (15, "Anuj", 65000, "AndroidDev"), (12, "Virendra", 76000, "Recruiter"), (76, "Shreeya", 43000, "DataAnalyst"), (43, "Prajwal", 54000,"CloudEngineer"), (65, "Harshad", 64000, "AIEngineer"), (88, "Pratik", 76000, "Testing"), (90, "Soham", 78000, "DevOpsEngg"), (72, "Rohan",80000, "JavaDevloper");

Query OK, 10 rows affected (0.08 sec)

Records: 10  Duplicates: 0  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  45000 | Manager       |

|     27 | Sakshi   |  55000 | WebDeveloper  |

|     15 | Anuj     |  65000 | AndroidDev    |

|     12 | Virendra |  76000 | Recruiter     |

|     76 | Shreeya  |  43000 | DataAnalyst   |

|     43 | Prajwal  |  54000 | CloudEngineer |

|     65 | Harshad  |  64000 | AIEngineer    |

|     88 | Pratik   |  76000 | Testing       |

|     90 | Soham    |  78000 | DevOpsEngg    |

|     72 | Rohan    |  80000 | JavaDevloper  |

+--------+----------+--------+---------------+

10 rows in set (0.01 sec)





**2) Find the name of the employee along with their id.**

mysql> SELECT name, emp\_id FROM Employee2;

+----------+--------+

| name     | emp\_id |

+----------+--------+

| Shubham  |     21 |

| Sakshi   |     27 |

| Anuj     |     15 |

| Virendra |     12 |

| Shreeya  |     76 |

| Prajwal  |     43 |

| Harshad  |     65 |

| Pratik   |     88 |

| Soham    |     90 |

| Rohan    |     72 |

+----------+--------+

10 rows in set (0.00 sec)





**3) Find name of the employees whose salary is >50,000.**

mysql> SELECT name FROM Employee2 WHERE salary>50000;

+----------+

| name     |

+----------+

| Sakshi   |

| Anuj     |

| Virendra |

| Prajwal  |

| Harshad  |

| Pratik   |

| Soham    |

| Rohan    |

+----------+

8 rows in set (0.02 sec)





**4) Find name of the employees whose salary is <60,000.**

mysql> SELECT name FROM Employee2 WHERE salary < 60000;

+---------+

| name    |

+---------+

| Shubham |

| Sakshi  |

| Shreeya |

| Prajwal |

+---------+

4 rows in set (0.00 sec)





**5) Update designation of employee 12 to ‘Asst.Prof.’**



mysql> UPDATE Employee2 set designation = "Asst.Prof" WHERE emp\_id = 12;

Query OK, 1 row affected (0.02 sec)

Rows matched: 1  Changed: 1  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  45000 | Manager       |

|     27 | Sakshi   |  55000 | WebDeveloper  |

|     15 | Anuj     |  65000 | AndroidDev    |

|     12 | Virendra |  76000 | Asst.Prof     |

|     76 | Shreeya  |  43000 | DataAnalyst   |

|     43 | Prajwal  |  54000 | CloudEngineer |

|     65 | Harshad  |  64000 | AIEngineer    |

|     88 | Pratik   |  76000 | Testing       |

|     90 | Soham    |  78000 | DevOpsEngg    |

|     72 | Rohan    |  80000 | JavaDevloper  |

+--------+----------+--------+---------------+

10 rows in set (0.00 sec)





**6) Delete the employees having designation WebDeveloper.**

mysql> DELETE FROM Employee2 where designation = "WebDeveloper";

Query OK, 1 row affected (0.01 sec)



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  45000 | Manager       |

|     15 | Anuj     |  65000 | AndroidDev    |

|     12 | Virendra |  76000 | Asst.Prof     |

|     76 | Shreeya  |  43000 | DataAnalyst   |

|     43 | Prajwal  |  54000 | CloudEngineer |

|     65 | Harshad  |  64000 | AIEngineer    |

|     88 | Pratik   |  76000 | Testing       |

|     90 | Soham    |  78000 | DevOpsEngg    |

|     72 | Rohan    |  80000 | JavaDevloper  |

+--------+----------+--------+---------------+

9 rows in set (0.01 sec)





**7) Increment the salary of employees by 5%.**

mysql> UPDATE Employee2 SET salary = salary\*1.05;

Query OK, 9 rows affected (0.02 sec)

Rows matched: 9  Changed: 9  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  47250 | Manager       |

|     15 | Anuj     |  68250 | AndroidDev    |

|     12 | Virendra |  79800 | Asst.Prof     |

|     76 | Shreeya  |  45150 | DataAnalyst   |

|     43 | Prajwal  |  56700 | CloudEngineer |

|     65 | Harshad  |  67200 | AIEngineer    |

|     88 | Pratik   |  79800 | Testing       |

|     90 | Soham    |  81900 | DevOpsEngg    |

|     72 | Rohan    |  84000 | JavaDevloper  |

+--------+----------+--------+---------------+

9 rows in set (0.00 sec)





**8) Increment the salary of employees by 6% if salary is greater than 80000.**

mysql> UPDATE Employee2 SET salary = salary\*1.06 WHERE salary >80000;

Query OK, 2 rows affected (0.01 sec)

Rows matched: 2  Changed: 2  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  47250 | Manager       |

|     15 | Anuj     |  68250 | AndroidDev    |

|     12 | Virendra |  79800 | Asst.Prof     |

|     76 | Shreeya  |  45150 | DataAnalyst   |

|     43 | Prajwal  |  56700 | CloudEngineer |

|     65 | Harshad  |  67200 | AIEngineer    |

|     88 | Pratik   |  79800 | Testing       |

|     90 | Soham    |  86814 | DevOpsEngg    |

|     72 | Rohan    |  89040 | JavaDevloper  |

+--------+----------+--------+---------------+





**9) Find the name of employees having salary between 50000 and 80000.**

mysql> SELECT name from Employee2 WHERE salary>50000 AND salary<80000;

+----------+

| name     |

+----------+

| Anuj     |

| Virendra |

| Prajwal  |

| Harshad  |

| Pratik   |

+----------+

5 rows in set (0.01 sec)





**10) Find employees having salary null**

mysql> SELECT name FROM Employee2 WHERE salary = null;

Empty set (0.00 sec)





**11) Decrement the salary of employees by 3%.**

mysql> UPDATE Employee2 SET salary = salary - salary\*0.03;

Query OK, 9 rows affected (0.01 sec)

Rows matched: 9  Changed: 9  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  45833 | Manager       |

|     15 | Anuj     |  66203 | AndroidDev    |

|     12 | Virendra |  77406 | Asst.Prof     |

|     76 | Shreeya  |  43796 | DataAnalyst   |

|     43 | Prajwal  |  54999 | CloudEngineer |

|     65 | Harshad  |  65184 | AIEngineer    |

|     88 | Pratik   |  77406 | Testing       |

|     90 | Soham    |  84210 | DevOpsEngg    |

|     72 | Rohan    |  86369 | JavaDevloper  |

+--------+----------+--------+---------------+

9 rows in set (0.00 sec)





**12) Find employees who do not have designation as ‘DataAnalyst’**

mysql> SELECT name FROM Employee2 WHERE designation != "Testing";

+----------+

| name     |

+----------+

| Shubham  |

| Anuj     |

| Virendra |

| Shreeya  |

| Prajwal  |

| Harshad  |

| Soham    |

| Rohan    |

+----------+

8 rows in set (0.00 sec)





**13) Identify those employees whose salaries exceed 100000 after receiving a 25% salary increase.**

mysql> SELECT name FROM Employee2 WHERE salary\*1.25 > 100000;

+-------+

| name  |

+-------+

| Soham |

| Rohan |

+-------+

2 rows in set (0.00 sec)





**14)find those employees whose designation is ‘DevOpsEngg’**

mysql> SELECT name FROM EMPLOYEE2 WHERE designation = "DevOpsEngg";

+-------+

| name  |

+-------+

| Soham |

+-------+

1 row in set (0.00 sec)





**15) Increment the salary of employees who is ‘DevOpsEngg’ by 4%.**

mysql> UPDATE Employee2 set salary = salary\*1.04 WHERE designation = "DevOpsEngg";

Query OK, 1 row affected (0.01 sec)

Rows matched: 1  Changed: 1  Warnings: 0



mysql> SELECT \* FROM Employee2;

+--------+----------+--------+---------------+

| emp\_id | name     | salary | designation   |

+--------+----------+--------+---------------+

|     21 | Shubham  |  45833 | Manager       |

|     15 | Anuj     |  66203 | AndroidDev    |

|     12 | Virendra |  77406 | Asst.Prof     |

|     76 | Shreeya  |  43796 | DataAnalyst   |

|     43 | Prajwal  |  54999 | CloudEngineer |

|     65 | Harshad  |  65184 | AIEngineer    |

|     88 | Pratik   |  77406 | Testing       |

|     90 | Soham    |  87578 | DevOpsEngg    |

|     72 | Rohan    |  86369 | JavaDevloper  |

+--------+----------+--------+---------------+

9 rows in set (0.00 sec)







**B. Create an Emp table with the following fields:**

**(EmpNo, EmpName, Job, Basic, DA, HRA, PF, GrossPay, NetPay)**

**(Calculate DA as 30% of Basic and HRA as 40% of Basic)**

**(a) Insert Five Records and calculate GrossPay and NetPay.**

**(b) If NetPay is less than Rs. 10000 then increment it by Rs. 1200**

**(c) Display the employees whose GrossPay lies between 10,000 \& 20,000**





**Create Table:**

mysql> CREATE TABLE Emp(EmpNo INT PRIMARY KEY, EmpName VARCHAR(20), Job VARCHAR(30), Basic DECIMAL(10,2), DA DECIMAL(10,2), HRA DECIMAL(10,2), PF DECIMAL(10,2), GrossPay DECIMAL(10,2), NetPay DECIMAL(10,2));

Query OK, 0 rows affected (0.06 sec)





**(a) Insert Five Records and calculate GrossPay and NetPay.**
mysql> INSERT INTO Emp(EmpNo, EmpName, Job, Basic) VALUES (27,"Shubham","Manager",20000),(17,"Anuj","CloudEngg",12000),(9,"Shreeya","DevopsEngg",15000),(40,"Prajwal","WebDeveloper",9000),(11,"Virendra","AndroidDev",18000);

Query OK, 5 rows affected (0.01 sec)

Records: 5  Duplicates: 0  Warnings: 0



mysql> DESC Emp;

+----------+---------------+------+-----+---------+-------+

| Field    | Type          | Null | Key | Default | Extra |

+----------+---------------+------+-----+---------+-------+

| EmpNo    | int           | NO   | PRI | NULL    |       |

| EmpName  | varchar(20)   | YES  |     | NULL    |       |

| Job      | varchar(30)   | YES  |     | NULL    |       |

| Basic    | decimal(10,2) | YES  |     | NULL    |       |

| DA       | decimal(10,2) | YES  |     | NULL    |       |

| HRA      | decimal(10,2) | YES  |     | NULL    |       |

| PF       | decimal(10,2) | YES  |     | NULL    |       |

| GrossPay | decimal(10,2) | YES  |     | NULL    |       |

| NetPay   | decimal(10,2) | YES  |     | NULL    |       |

+----------+---------------+------+-----+---------+-------+

9 rows in set (0.00 sec)





**Calculations**:
mysql> UPDATE Emp SET DA = Basic \* 0.30;

Query OK, 5 rows affected (0.01 sec)

Rows matched: 5  Changed: 5  Warnings: 0



mysql> UPDATE Emp SET HRA = Basic \* 0.40;

Query OK, 5 rows affected (0.01 sec)

Rows matched: 5  Changed: 5  Warnings: 0



mysql> UPDATE Emp SET PF = Basic \* 0.12;

Query OK, 5 rows affected (0.01 sec)

Rows matched: 5  Changed: 5  Warnings: 0



mysql> UPDATE Emp SET GrossPay = Basic + DA + HRA;

Query OK, 5 rows affected (0.01 sec)

Rows matched: 5  Changed: 5  Warnings: 0



mysql> UPDATE Emp SET NetPay = GrossPay - PF;

Query OK, 5 rows affected (0.01 sec)

Rows matched: 5  Changed: 5  Warnings: 0



mysql> SELECT \* FROM Emp;

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

| EmpNo | EmpName  | Job          | Basic    | DA      | HRA     | PF      | GrossPay | NetPay   |

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

|     9 | Shreeya  | DevopsEngg   | 15000.00 | 4500.00 | 6000.00 | 1800.00 | 25500.00 | 23700.00 |

|    11 | Virendra | AndroidDev   | 18000.00 | 5400.00 | 7200.00 | 2160.00 | 30600.00 | 28440.00 |

|    17 | Anuj     | CloudEngg    | 12000.00 | 3600.00 | 4800.00 | 1440.00 | 20400.00 | 18960.00 |

|    27 | Shubham  | Manager      | 20000.00 | 6000.00 | 8000.00 | 2400.00 | 34000.00 | 31600.00 |

|    40 | Prajwal  | WebDeveloper |  9000.00 | 2700.00 | 3600.00 | 1080.00 | 15300.00 | 14220.00 |

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

5 rows in set (0.00 sec)





**(b) If NetPay is less than Rs. 20000 then increment it by Rs. 1200**

mysql> UPDATE Emp SET NetPay = NetPay + 1200 WHERE NetPay < 20000;

Query OK, 2 rows affected (0.01 sec)

Rows matched: 2  Changed: 2  Warnings: 0



mysql> SELECT \* FROM Emp;

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

| EmpNo | EmpName  | Job          | Basic    | DA      | HRA     | PF      | GrossPay | NetPay   |

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

|     9 | Shreeya  | DevopsEngg   | 15000.00 | 4500.00 | 6000.00 | 1800.00 | 25500.00 | 23700.00 |

|    11 | Virendra | AndroidDev   | 18000.00 | 5400.00 | 7200.00 | 2160.00 | 30600.00 | 28440.00 |

|    17 | Anuj     | CloudEngg    | 12000.00 | 3600.00 | 4800.00 | 1440.00 | 20400.00 | 20160.00 |

|    27 | Shubham  | Manager      | 20000.00 | 6000.00 | 8000.00 | 2400.00 | 34000.00 | 31600.00 |

|    40 | Prajwal  | WebDeveloper |  9000.00 | 2700.00 | 3600.00 | 1080.00 | 15300.00 | 15420.00 |

+-------+----------+--------------+----------+---------+---------+---------+----------+----------+

5 rows in set (0.00 sec)





**(c) Display the employees whose GrossPay lies between 20,000 \& 30,000**

mysql> SELECT \* FROM Emp WHERE GrossPay BETWEEN 20000 AND 30000;

+-------+---------+------------+----------+---------+---------+---------+----------+----------+

| EmpNo | EmpName | Job        | Basic    | DA      | HRA     | PF      | GrossPay | NetPay   |

+-------+---------+------------+----------+---------+---------+---------+----------+----------+

|     9 | Shreeya | DevopsEngg | 15000.00 | 4500.00 | 6000.00 | 1800.00 | 25500.00 | 23700.00 |

|    17 | Anuj    | CloudEngg  | 12000.00 | 3600.00 | 4800.00 | 1440.00 | 20400.00 | 20160.00 |

+-------+---------+------------+----------+---------+---------+---------+----------+----------+

2 rows in set (0.00 sec)



