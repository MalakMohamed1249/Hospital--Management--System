package javaapplication29;
import java.util.ArrayList;
import java.util.Scanner;

public class HospitalSystem {
  private static  ArrayList <Appointment > appointments = new  ArrayList <>();
   private static  ArrayList <Patient > patients = new  ArrayList <>();
   private static  ArrayList <Doctor > doctors = new  ArrayList <>();
    
    public static  Appointment getAppointment(String id){
        for (int i =0 ; i <= appointments.size() -1;i++){
            if (appointments.get(i).getAppointmentID().equals(id)){
               return  appointments.get(i);
            }
        }
         System.out.println("appointment not found");
                return null;
    }
    
     public static Patient  getpatient(String id){
        for (int i =0 ; i <= patients.size() -1;i++){
            if (patients.get(i).getIDpatient().equals(id)){
               return  patients.get(i);
            }  
        }
         System.out.println("patient not found");
                return null;
    }
     
     public static Doctor  getdoctor(String id){
        for (int i =0 ; i <= doctors.size() -1;i++){
            if (doctors.get(i).getIDdoctor().equals(id)){
               return  doctors.get(i);
            }  
        }
         System.out.println("doctor not found");
                return null;
    }
      
     public static void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("Doctor added: " + d.getName());
    }
      public static void addPatient(Patient p) {
        patients.add(p);
        System.out.println("Patient added: " + p.getName());
    }
      
      public static void addAppointment(Appointment a) {
        appointments.add(a);
        System.out.println("Appointment booked");
        
    }
       public static void viewAllDoctors() {
         if(doctors.isEmpty()){
                 System.out.println("no doctors");
             }  else{
        for (Doctor d : doctors) {
            d.ViewPersonalinfo();
        }
    }
       }
         public static void viewAllPatients() {
             if(patients.isEmpty()){
                 System.out.println("no patients");
             }else{
        for (Patient p : patients) {
            p.ViewPersonalinfo();
        }
         }
}
         public static void viewAppointments() {
             if(appointments.isEmpty()){
                 System.out.println("no appointments");
             }else{
        for (Appointment a : appointments) {
            a.displayAppointment();
        }
             }
    }
         
   public static void totalStatsu(){
       int complete=0;
       int cancel = 0;
       int confirmed=0;
       for(Appointment a:appointments){
       String A=a.getStatus();
       if(A.equals("cancel")){
       cancel++;    
       }
           if(A.equals("complete")){
           complete++;
       } 
           if(A.equals("confirmed")){
       confirmed++;
       }
       }
            System.out.println("cancel:"+cancel);
             System.out.println("complete:"+complete);
            System.out.println("confirmed:"+confirmed);    
   }      

    public static ArrayList<Appointment> getAppointments() {
        return appointments;
    }

    public static ArrayList<Patient> getPatients() {
        return patients;
    }

    public static ArrayList<Doctor> getDoctors() {
        return doctors;
    }
        
    
   public static Patient loginPatient(String username,String password){ 
      
          for (Patient p:patients){
            if (p.getUsername().equals(username)&&p.getPassword().equals(password)){
                return p;   
               }        
            } 
   return null;
    }
    
    public static Doctor loginDoctor(String username,String password){  
     for (Doctor d : doctors) {
        if (d.getUsername().equals(username)&&d.getPassword().equals(password)){
                return d;   
               }      
     } 
     return null  ;    
    }
  
    
}