package javaapplication29;
import java.util.ArrayList;
import java.util.Scanner;

public class Patient extends User {
    private int age;
     private String gender;
     private Doctor assigneddoctor;
     private static int totalPatient;
     private String IDpatient;
     private ArrayList<Appointment> P_appointments;
     public Patient(String name,String username,String password,String phone,int age,String gender){
    super(name,username,password,phone);  
     this.age=age;
         this.gender=gender;
   this.P_appointments = new ArrayList<>(); 
   totalPatient++;
   this.IDpatient ='P'+""+totalPatient;
}

    public ArrayList<Appointment> getP_appointments() {
        return P_appointments;
    }

    public void setAssigneddoctor(Doctor assigneddoctor) {
        this.assigneddoctor = assigneddoctor;
    }

    public Doctor getAssigneddoctor() {
        return assigneddoctor;
    }

    public String getIDpatient() {
        return IDpatient;
    }

    public static int getTotalPatient() {
        return totalPatient;
    }
     
    @Override
    public void ViewPersonalinfo(){
    super.ViewPersonalinfo();
    System.out.println("age : "+ age+ "\ngender : "+ gender+"\nID :"+IDpatient+"\nassigned doctor :"+assigneddoctor.getName() );
}
public void viewAssignedDoctor(){
    if(this.assigneddoctor == null){
        System.out.println("you donot have a doctor");
    }else{
    System.out.println(this.assigneddoctor.getName());
}
}
 public void Viewappointments(){
        if (this.P_appointments.isEmpty()){
        System.out.println("there is no appointments");
    }else{
        for(int i =0 ; i<= this.getP_appointments().size()-1;i++){
            System.out.print((i+1)+".");
           this.getP_appointments().get(i).displayAppointment();
        }
}
       
    }

public void bookAppointment(Scanner s){
    if(this.assigneddoctor == null){
        System.out.println("you donot have a doctor");
    }else{
    System.out.println("Enter Date:"); 
    String date=s.next();
    
     System.out.println("Enter Time:"); 
    String time=s.next();
    Appointment newAppointment=null;
    try{
    newAppointment=new Appointment(this.IDpatient,this.assigneddoctor.getIDdoctor(),date ,time);
     HospitalSystem.addAppointment(newAppointment);
     this.P_appointments.add(newAppointment);
     this.getAssigneddoctor().getD_appointments().add(newAppointment);
    }catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());

}
}

}
public void cancelAppointment(Scanner sc){
    if (this.P_appointments.isEmpty()){
        System.out.println("there is no appointments");
    }else{
    System.out.println("Choose an appointment");
    Viewappointments();
    int x = sc.nextInt();
  this.P_appointments.get((x-1)).setStatus("cancel");
}
}  

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }
}
