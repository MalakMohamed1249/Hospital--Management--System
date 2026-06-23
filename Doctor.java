package javaapplication29;
import java.util.ArrayList;
import java.util.Scanner;

public class Doctor extends User {
    private String specialization;
	private String department;
        private String IDdoctor;
         private static int totalDoctor;
	private ArrayList<Patient> assignedPatients;
	private ArrayList<Appointment> D_appointments;
public Doctor(String name,String username,String password,String phone ,String specialization,String department){
    super(name,username,password,phone);
		this.specialization = specialization;
		this.department = department;
    totalDoctor++;
         this.IDdoctor =  'D'+""+totalDoctor; 
    this.assignedPatients = new ArrayList<>();
    this.D_appointments = new ArrayList<>();

}

    public String getIDdoctor() {
        return IDdoctor;
    }
    @Override
    public void ViewPersonalinfo(){
    super.ViewPersonalinfo();
    System.out.println("Specialization : "+ specialization+ "\nDepartment : "+ department+"\nID :"+IDdoctor);
}

    public static int getTotalDoctor() {
        return totalDoctor;
    }

    public ArrayList<Appointment> getD_appointments() {
        return D_appointments;
    }

    public ArrayList<Patient> getAssignedPatients() {
        return assignedPatients;
    }
    

    public void Viewappointments(){
        if (this.D_appointments.isEmpty()){
        System.out.println("there is no appointments");
    }else{
        for(int i =0 ; i<= this.getD_appointments().size()-1;i++){
            System.out.print((i+1)+".");
           this.getD_appointments().get(i).displayAppointment();
        }
}
    }  
public void ViewassignedPatients(){
    if (this.assignedPatients.isEmpty()){
        System.out.println("there is no patients");
    }else{
        for(int i =0 ; i<= this.assignedPatients.size()-1;i++){ 
            System.out.println(this.assignedPatients.get(i).getName());  
        }
    }
}
public void updateAppointmentStatus(Scanner sc){
    if (this.D_appointments.isEmpty()){
        System.out.println("there is no appointments");
    }else{
        System.out.println("Choose an appointment");
        Viewappointments();
        int x = sc.nextInt();
        System.out.println("choose:\n" +"1.complete\n" +"2.cancel\n" +"3.confirmed"); 
        int y = sc.nextInt();
        switch(y){
            case 1:
                if(this.getD_appointments().get((x-1)).getStatus().equals("cancel")){
                    System.out.println("the appointment is canceled");
                }else{
                this.getD_appointments().get((x-1)).setStatus("complete");
                }
                break;
            case 2: 
                 this.getD_appointments().get((x-1)).setStatus("cancel");
                break;
            case 3:
                 this.getD_appointments().get((x-1)).setStatus("confirmed");
                break;
            default:
                System.out.println("invalid input");
        }
    }
}

    public String getSpecialization() {
        return specialization;
    }

    public String getDepartment() {
        return department;
    }


}

