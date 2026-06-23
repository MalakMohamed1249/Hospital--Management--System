package javaapplication29;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.io.*;
import java.util.*;
public class Main {

    public static void main(String[] args) {
     Scanner input =new Scanner (System.in); 
Admin A=new Admin();
int x=0;
String username;
String password;


do{
    try{
        System.out.println("1. Login as Admin\n2. Login as Doctor\n3. Login as Patient\n4. Exit"); 
System.out.println("Enter the operation you want:"); 
x=input.nextInt(); 
switch (x){
case 1:
   System.out.print("Enter username : ");
username = input.next();
if(A.getUsername().equals(username)){
System.out.print("Enter password: ");
password = input.next();
if(A.getPassword().equals(password)){
displayAdminMenu(input, A); 
} else{
System.out.println("password is wrong "); 
} 
} System.out.println("username is wrong"); 

break; 

case 2:
    System.out.println("Enter your username:");
      username=input.next();
      System.out.println("Enter your password:");
      password=input.next();
if(HospitalSystem.loginDoctor(username,password)!=null){
    displayDoctorMenu(input,username, password);
}else{
     System.out.println("somethind wrong,Login failed");}
break; 

case 3:
      System.out.println("Enter your username:");
      username=input.next();
      System.out.println("Enter your password:");
      password=input.next();
if(HospitalSystem.loginPatient(username,password)!=null){
    displayPatientMenu(input,username, password);
}else{
     System.out.println("somethind wrong,Login failed");}
break; 

case 4://without it,if i enter 4 it will consider as default
    saveSystem();
    break;
default: 
System.out.println("please enter a number between 1_4:"); 
} 

}
catch (InputMismatchException e)
{
System.out.println("Enter number: "); 
input.nextLine();
x=0;
}
catch(Exception e){
System.out.println("something wrong please try agin");
}
} while (x!=4);

input.close();

}


public static void displayAdminMenu(Scanner sc,Admin a){
int x=0;
do{
    try{
System.out.println("Admin Menu");
System.out.println("1. Add Doctor method\n2. Register Patient method \n3. Assign Patient to Doctor method");
System.out.println("4. Create Appointment method \n5. View All Doctors method \n6. View All Patients method");
System.out.println("7. View All Appointments method \n8. Search Patient by ID method \n9. Search Doctor by ID method");
System.out.println("10. Generate Reports method from report \n11. Save Data in file\n12. Logout return to first menu\n");
System.out.println("Enter the operation you want");
x=sc.nextInt();
sc.nextLine();
switch (x){
case 1:
    a.addDoctor(sc);
    saveSystem();
break; 
case 2:
    a.addPatient(sc);
      saveSystem();
break; 
case 3:
    a.assignPatientToDoctor(sc);
      saveSystem();
break; 
case 4:
    a.createAppointment(sc);
      saveSystem();
break; 
case 5:
    a.viewAlldoctors();
break; 
case 6:
    a.viewAllpatient();
break; 
case 7:
    a.viewAllappointment();
break; 
case 8:
    a.searchPatientByID(sc);
break; 
case 9:
    a.searchDoctorByID(sc);
break; 
case 10:
    a.GenerateReport();
break; 
case 11:
    saveSystem();
break; 
case 12:
    System.out.println("you are logout");
break;  
default: 
System.out.println("please enter a number between 1_12:"); 
} 
} catch (InputMismatchException e){
System.out.println("Enter a number"); 
sc.nextLine();
x=0;
}catch(Exception e){
System.out.println("something wrong");
}
} while(x!=12);
}


public static void displayDoctorMenu(Scanner d,String username,String password){
int x=0;
do{
    try{
System.out.println("Doctor Menu");
System.out.println("1. View My Profile\n2. View Assigned Patients\n3. View My Appointments");
System.out.println("4. Update Appointment Status\n5. Logout");
System.out.println("Enter the operation you want");
x=d.nextInt();
d.nextLine();
switch (x){
case 1:
    HospitalSystem.loginDoctor(username,password).ViewPersonalinfo();
break; 
case 2:
    HospitalSystem.loginDoctor(username,password).ViewassignedPatients();
break; 
case 3:
    HospitalSystem.loginDoctor(username,password).Viewappointments();
break; 
case 4:
    HospitalSystem.loginDoctor(username,password).updateAppointmentStatus(d);
      saveSystem();
break;
case 5:
    System.out.println("you are logout");
    break;
default: 
System.out.println("please enter a number between 1_5:"); 
} 
}catch (InputMismatchException e){
System.out.println("Enter a number"); 
d.nextLine();
x=0;
}catch(Exception e){
System.out.println("something wrong");
}
}while(x!=5);
}




public static void displayPatientMenu (Scanner p,String username,String password){
int x=0;
do{
    try{
System.out.println("Patient Menu");
System.out.println("1. View My Profile\n2. View Assigned Doctor\n3. View My Appointments");
System.out.println("4. Book Appointment\n5. Cancel Appointment\n6. Logout");
System.out.println("Enter the operation you want");
x=p.nextInt();
p.nextLine();
switch (x){
case 1:
    HospitalSystem.loginPatient(username, password).ViewPersonalinfo();
break; 
case 2:
    HospitalSystem.loginPatient(username, password).viewAssignedDoctor();
break; 
case 3:
    HospitalSystem.loginPatient(username, password).Viewappointments();
break; 
case 4:
    HospitalSystem.loginPatient(username, password).bookAppointment(p);
      saveSystem();
break; 
case 5:
    HospitalSystem.loginPatient(username, password).cancelAppointment(p);
      saveSystem();
break;
case 6:
    System.out.println("you are logout");
    break;
default: 
System.out.println("please enter a number between 1_6:"); 
} 
} catch (InputMismatchException e){
System.out.println("Enter a number"); 
p.nextLine();
x=0;
}catch(Exception e){
System.out.println("something wrong");
}} while(x!=6);
}

public static void saveSystem() {
    fileManger.saveAllData();
    }
    
}