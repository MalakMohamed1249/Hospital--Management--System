package javaapplication29;

import java.util.Scanner;


public class Admin {
    private String Username ="admin";
    private String Password ="1234";
 public void addDoctor(Scanner d) {
System.out.print("Enter Name: ");
String name = d. nextLine();

System.out.print("Enter Username for Login: ");
String username = d.next();

System.out.print("Enter Password: ");
String password = d.next();

System.out.print("Enter Specialization: ");
String Specialization= d.next();

System.out.print("Enter Department: ");
String Department= d.next();

System.out.print("Enter Phone number: ");
String Phonenumber = d.next();

Doctor newDoctor = new Doctor(name, username, password, Phonenumber,Specialization,Department);
HospitalSystem.addDoctor(newDoctor);

}
 
 public void addPatient(Scanner d){
 System.out.print("Enter Name: ");
String name = d. nextLine();

System.out.print("Enter Username for Login: ");
String username = d.next();

System.out.print("Enter Password: ");
String password = d.next(); 
System.out.print("Enter Phone number: ");
String Phonenumber = d.next();

System.out.print("Enter Age: ");
int age = d.nextInt();

System.out.print("Enter Gender : ");
String gender = d.next();

Patient newPatient=new Patient(name, username, password, Phonenumber,age,gender);
HospitalSystem.addPatient(newPatient);

 }
 
 public void assignPatientToDoctor(Scanner a){
 System.out.println("Enter Doctor ID:");
 String idD=a.next();
 
 System.out.println("Enter Patient ID:");
 String idP=a.next();

 Patient p=HospitalSystem.getpatient(idP);
 Doctor d=HospitalSystem.getdoctor(idD);
 if(p==null||d==null){
     return;
 }
 p.setAssigneddoctor(d);
 d.getAssignedPatients().add(p);
     System.out.println("Done");
 }
 
  public void createAppointment(Scanner c){
      System.out.println("Enter Patient ID:");
      String id=c.next();
      System.out.println("Enter Time:");
      String time=c.next();
      System.out.println("Enter Date:");
      String date=c.next();
      Patient  p =HospitalSystem.getpatient(id);
      if(p == null){
          return;
      }
      if(p.getAssigneddoctor()==null){
          System.out.println("You don't assign doctor,please assign a doctor before create appointment");
          return;
      }
       Appointment newAppointment = null;
       try{
      newAppointment=new Appointment(p,date ,time);
      HospitalSystem.addAppointment(newAppointment);
      p.getP_appointments().add(newAppointment);
      p.getAssigneddoctor().getD_appointments().add(newAppointment);
      System.out.println("Done");
       }catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());

} 
  }
 
  public void viewAlldoctors(){
   HospitalSystem.viewAllDoctors();
  }
                                                   
   public void viewAllpatient(){
   HospitalSystem.viewAllPatients();
  }
   
   public void viewAllappointment(){
   HospitalSystem.viewAppointments();
  }
     
   public void searchDoctorByID(Scanner s){
       System.out.println("Enter ID:");  
       String id=s.next();
       HospitalSystem.getdoctor(id).ViewPersonalinfo();
   } 
     
   public void searchPatientByID(Scanner s){
       System.out.println("Enter ID:"); 
       String id=s.next(); 
        HospitalSystem.getpatient(id).ViewPersonalinfo();
   }
    
   
   public void GenerateReport(){
       System.out.println("total number of doctors"+Doctor.getTotalDoctor());
              System.out.println("total number of patients"+Patient.getTotalPatient());
              
        HospitalSystem.totalStatsu();
        int max=HospitalSystem.getDoctors().get(0).getD_appointments().size();
        int x=0;
        for(int i = 0; i<= HospitalSystem.getDoctors().size()-1;i++){
            if(HospitalSystem.getDoctors().get(i).getD_appointments().size()>max){
             max=HospitalSystem.getDoctors().get(i).getD_appointments().size();
             x=i;
            }
           
        }
        
    System.out.println("Top doctor:"+HospitalSystem.getDoctors().get(x).getName());
   }

    public String getUsername() {
        return Username;
    }

    public String getPassword() {
        return Password;
    }
     
     
     
     
     
     
         
     
}