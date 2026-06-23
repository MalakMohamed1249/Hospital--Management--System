package javaapplication29;

public class Appointment {
   private String AppointmentID;
    private String PatientID;
     private String DoctorID;
     private String Date;
     private String Time;
     private String Status;
     private static int totalAppointment;
     public Appointment (Patient p ,String Date , String Time ){
               this.PatientID = p.getIDpatient();
               this.Status = "confirmed";
         this.DoctorID = p.getAssigneddoctor().getIDdoctor();
          totalAppointment++;
          this.AppointmentID = 'A'+""+ totalAppointment;
         if (  HospitalSystem.getdoctor(this.DoctorID).getD_appointments().isEmpty()){
                             this.Date = Date; 
                               this.Time = Time;   
        }  else{ 
         
boolean b = false;
boolean a = false ;
          for(int i = 0; i <=HospitalSystem.getdoctor(this.DoctorID).getD_appointments().size()-1 ;i++ ){
      if ( HospitalSystem.getdoctor(this.DoctorID).getD_appointments().get(i).Date.equals(Date)){
         b = true;
         break;
                }
}
           for(int i = 0; i <=HospitalSystem.getdoctor(this.DoctorID).getD_appointments().size()-1 ;i++ ){
       if ( HospitalSystem.getdoctor(this.DoctorID).getD_appointments().get(i).Time.equals(Time)){
      a = true;
      break;
           }
           }
       if (a&&b) {
        throw new IllegalArgumentException("doctor has an appointment"); 
       }else{
           this.Date = Date; 
            this.Time = Time;   
       }


     }
                  }
    public Appointment(String PatientID,String DoctorID,String Date , String Time){
               this.Status = "confirmed";  
               this.PatientID =PatientID;
               this.DoctorID = DoctorID;
          totalAppointment++;
          this.AppointmentID = 'A'+""+ totalAppointment;
          if ( HospitalSystem.getdoctor(this.DoctorID).getD_appointments().isEmpty()){
                             this.Date = Date; 
                               this.Time = Time;   
        }  else{ 
            
        boolean b = false;
          boolean a = false ;
          for(int i = 0; i <=HospitalSystem.getdoctor(this.DoctorID).getD_appointments().size()-1 ;i++ ){
      if ( HospitalSystem.getdoctor(this.DoctorID).getD_appointments().get(i).Date.equals(Date)){
         b = true;
         break;
                }
}
           for(int i = 0; i <=HospitalSystem.getdoctor(this.DoctorID).getD_appointments().size()-1 ;i++ ){
       if ( HospitalSystem.getdoctor(this.DoctorID).getD_appointments().get(i).Time.equals(Time)){
      a = true;
      break;
           }
           }
       if (a&&b) {
        throw new IllegalArgumentException("doctor has an appointment"); 
       }else{
           this.Date = Date; 
            this.Time = Time;   
       }
    }
    }
  public Appointment(String PatientID, String DoctorID, String Date, String Time, String Status) {
        this.AppointmentID = AppointmentID;
        this.PatientID = PatientID;
        this.DoctorID = DoctorID;
        this.Date = Date;
        this.Time = Time;
        this.Status = Status;
    }   
     
    public String getAppointmentID() {
        return AppointmentID;
    }
    public void displayAppointment (){
        System.out.println(AppointmentID +","+PatientID +","+DoctorID +","+Date +","+ Time +","+Status );
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public String getStatus() {
        return Status;
    }

    public String getPatientID() {
        return PatientID;
    }

    public String getDoctorID() {
        return DoctorID;
    }

    public String getDate() {
        return Date;
    }

    public String getTime() {
        return Time;
    }

    public static int getTotalAppointment() {
        return totalAppointment;
    }
     
    
}
