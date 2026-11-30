**A. Consider the student schema as shown below:** 

**Student (Roll no, Name, Address, class)** 

**Department(Id, Name, No. of students)** 

**Elective\_Course(Name, Course\_Id)** 

**Write the correct syntax statements to do the following:**  

**1. Create relation/table for Student, Department, Elective\_Course.** 

**2. Use the Alter command to change the table structure e.g. Change the width of address** 

**type, no. of student, etc.** 

**3. Add one column Establishment\_year in Department table.** 

**4. Use different form of drop statement to perform following.** 

**a. To delete an entire table.** 

**b. To observe the effect of truncate statement.** 

**5. Rename Elective\_Course table to Elecourse.**  



**1.** 

mysql> CREATE DATABASE college;

Query OK, 1 row affected (0.04 sec)



mysql> USE college;

Database changed



mysql> CREATE TABLE Student(Roll\_no INT PRIMARY KEY, Name VARCHAR(50), Address VARCHAR(100), Class VARCHAR(20));

Query OK, 0 rows affected (0.10 sec)



mysql> CREATE TABLE Department(Id INT PRIMARY KEY, Name VARCHAR(50), No\_of\_students INT);

Query OK, 0 rows affected (0.04 sec)



mysql> CREATE TABLE Elective\_Course(Name VARCHAR(50), Course\_Id INT PRIMARY KEY);

Query OK, 0 rows affected (0.04 sec)



**2.** 

mysql> ALTER TABLE Student MODIFY Address VARCHAR(200);

Query OK, 0 rows affected (0.04 sec)

Records: 0  Duplicates: 0  Warnings: 0



mysql> ALTER TABLE Department MODIFY No\_of\_students BIGINT;

Query OK, 0 rows affected (0.08 sec)

Records: 0  Duplicates: 0  Warnings: 0



**3.**

mysql> ALTER TABLE Department ADD Establishment\_year INT;

Query OK, 0 rows affected (0.11 sec)

Records: 0  Duplicates: 0  Warnings: 0



mysql> DESC Department;

+--------------------+-------------+------+-----+---------+-------+

| Field              | Type        | Null | Key | Default | Extra |

+--------------------+-------------+------+-----+---------+-------+

| Id                 | int         | NO   | PRI | NULL    |       |

| Name               | varchar(50) | YES  |     | NULL    |       |

| No\_of\_students     | bigint      | YES  |     | NULL    |       |

| Establishment\_year | int         | YES  |     | NULL    |       |

+--------------------+-------------+------+-----+---------+-------+





**4.**

**4.a)**

mysql> DROP TABLE Student;

Query OK, 0 rows affected (0.03 sec)



mysql> SHOW TABLES;

+-------------------+

| Tables\_in\_college |

+-------------------+

| department        |

| elective\_course   |

+-------------------+

2 rows in set (0.02 sec)



**4.b)**

mysql> INSERT INTO Department VALUES (1, 'CSE', 120, 2005);

Query OK, 1 row affected (0.02 sec)



mysql> INSERT INTO Department VALUES (2, 'ECE', 100, 2006);

Query OK, 1 row affected (0.01 sec)



mysql> TRUNCATE TABLE Department;

Query OK, 0 rows affected (0.06 sec)



mysql> SELECT \* FROM Department;

Empty set (0.01 sec)





**5.**

mysql> RENAME TABLE Elective\_Course TO Elecourse;

Query OK, 0 rows affected (0.04 sec)



mysql> SHOW TABLES;

+-------------------+

| Tables\_in\_college |

+-------------------+

| department        |

| elecourse         |

+-------------------+

2 rows in set (0.00 sec)







**B. 1. Create a table EMPLOYEE1 with following schema:** 

**(Emp\_no, E\_name, E\_address, E\_ph\_no, Dept\_no, Dept\_name,Job\_id , Salary)** 

**2. Add a new column; HIREDATE to the existing relation.** 

**3. Change the datatype of JOB\_ID from char to varchar2.** 

**4. Change the name of column/field Emp\_no to E\_no.** 

**5. Modify the column width of the job field of emp table.**



mysql> USE college;

Database changed



**1.**

mysql> CREATE TABLE EMPLOYEE1 (Emp\_no INT, E\_name VARCHAR(30), E\_address VARCHAR(50), E\_ph\_no VARCHAR(15), Dept\_no INT, Dept\_name VARCHAR(30), Job\_id CHAR(10), Salary INT);

Query OK, 0 rows affected (0.20 sec)



**2.**

mysql> ALTER TABLE EMPLOYEE1 ADD HIREDATE DATE;

Query OK, 0 rows affected (0.11 sec)

Records: 0  Duplicates: 0  Warnings: 0



**3.**

mysql> ALTER TABLE EMPLOYEE1 MODIFY Job\_id VARCHAR(20);

Query OK, 0 rows affected (0.11 sec)

Records: 0  Duplicates: 0  Warnings: 0



**4.**

mysql> ALTER TABLE EMPLOYEE1 CHANGE Emp\_no E\_no INT;

Query OK, 0 rows affected (0.03 sec)

Records: 0  Duplicates: 0  Warnings: 0



**5.**

mysql> ALTER TABLE EMPLOYEE1 MODIFY Job\_id VARCHAR(30);

Query OK, 0 rows affected (0.02 sec)

Records: 0  Duplicates: 0  Warnings: 0



mysql> DESC EMPLOYEE1;

+-----------+-------------+------+-----+---------+-------+

| Field     | Type        | Null | Key | Default | Extra |

+-----------+-------------+------+-----+---------+-------+

| E\_no      | int         | YES  |     | NULL    |       |

| E\_name    | varchar(30) | YES  |     | NULL    |       |

| E\_address | varchar(50) | YES  |     | NULL    |       |

| E\_ph\_no   | varchar(15) | YES  |     | NULL    |       |

| Dept\_no   | int         | YES  |     | NULL    |       |

| Dept\_name | varchar(30) | YES  |     | NULL    |       |

| Job\_id    | varchar(30) | YES  |     | NULL    |       |

| Salary    | int         | YES  |     | NULL    |       |

| HIREDATE  | date        | YES  |     | NULL    |       |

+-----------+-------------+------+-----+---------+-------+

9 rows in set (0.09 sec)







**C.Create the tables described below**

**Table Name   : PRODUCT\_MASTER**

**Description  : used to store product information**



**+--------------+-----------+------+----------------------+**

**| Column Name  | Data Type | Size | Attributes           |**

**+--------------+-----------+------+----------------------+**

**| PRODUCTNO    | Varchar2  | 6    | Primary Key          |**

**| DESCRIPTION  | Varchar2  | 15   | Not Null             |**

**| PROFITPERCENT| Varchar2  | 4,2  | Not Null             |**

**| UNITMEASURE  | Varchar2  | 10   | Not Null             |**

**| QTYONHAND    | Number    | 8    | Not Null             |**

**| REORDERLVL   | Number    | 8    | Not Null             |**

**| SELLPRICE    | Number    | 8,2  | Not Null, cannot be 0|**

**| COSTPRICE    | Number    | 8,2  | Not Null, cannot be 0|**

**+--------------+-----------+------+----------------------+**





mysql> CREATE TABLE PRODUCT\_MASTER (PRODUCTNO VARCHAR(6) PRIMARY KEY, DESCRIPTION VARCHAR(15) NOT NULL, PROFITPERCENT DECIMAL(4,2) NOT NULL, UNITMEASURE VARCHAR(10) NOT NULL, QTYONHAND INT NOT NULL, REORDERLVL INT NOT NULL, SELLPRICE DECIMAL(8,2) NOT NULL CHECK (SELLPRICE > 0), COSTPRICE DECIMAL(8,2) NOT NULL CHECK (COSTPRICE > 0));

Query OK, 0 rows affected (0.04 sec)



mysql> DESC PRODUCT\_MASTER;

+---------------+--------------+------+-----+---------+-------+

| Field         | Type         | Null | Key | Default | Extra |

+---------------+--------------+------+-----+---------+-------+

| PRODUCTNO     | varchar(6)   | NO   | PRI | NULL    |       |

| DESCRIPTION   | varchar(15)  | NO   |     | NULL    |       |

| PROFITPERCENT | decimal(4,2) | NO   |     | NULL    |       |

| UNITMEASURE   | varchar(10)  | NO   |     | NULL    |       |

| QTYONHAND     | int          | NO   |     | NULL    |       |

| REORDERLVL    | int          | NO   |     | NULL    |       |

| SELLPRICE     | decimal(8,2) | NO   |     | NULL    |       |

| COSTPRICE     | decimal(8,2) | NO   |     | NULL    |       |

+---------------+--------------+------+-----+---------+-------+

8 rows in set (0.01 sec)















&nbsp;	









