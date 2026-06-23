package javaapplication29;
import java.io.*;
import java.util.*;
public class fileManger {
    private static final String DOCTORS_FILE = "doctors.txt";
    private static final String PATIENTS_FILE = "patients.txt";
    private static final String APPOINTMENTS_FILE = "appointments.txt";
    private static final String USERS_FILE = "users.txt";
    private static final String DELIMITER = ",";
    
    public static void saveAllData() {
        saveDoctors();
        savePatients();
        saveAppointments();
        saveUsers(); 
    }

    private static void saveDoctors() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DOCTORS_FILE))) {
            for (Doctor d : HospitalSystem.getDoctors()) {
                writer.println(
                        d.getName() + DELIMITER +
                        d.getUsername() + DELIMITER +
                        d.getPassword() + DELIMITER +
                        d.getPhone() + DELIMITER +
                        d.getSpecialization() + DELIMITER +
                        d.getDepartment()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving doctors.");
        }
    }
   
    private static void savePatients() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(PATIENTS_FILE))) {
            for (Patient p : HospitalSystem.getPatients()) {
                String docID = (p.getAssigneddoctor() != null) ? p.getAssigneddoctor().getIDdoctor(): "null";

                writer.println(
                        p.getName() + DELIMITER +
                        p.getUsername() + DELIMITER +
                        p.getPassword() + DELIMITER +
                        p.getPhone() + DELIMITER +
                        p.getAge() + DELIMITER +
                        p.getGender() + DELIMITER +
                        docID
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving patients.");
        }
    }
    
    private static void saveAppointments() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(APPOINTMENTS_FILE))) {
            for (Appointment a : HospitalSystem.getAppointments()) {
                writer.println(
                        a.getPatientID() + DELIMITER +
                        a.getDoctorID() + DELIMITER +
                        a.getDate() + DELIMITER +
                        a.getTime() + DELIMITER +
                        a.getStatus()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving appointments.");
        }
    }
    
    private static void saveUsers() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (Doctor d : HospitalSystem.getDoctors()) {
                writer.println(d.getUsername() + DELIMITER + d.getPassword() + ",Doctor");
            }
            for (Patient p : HospitalSystem.getPatients()) {
                writer.println(p.getUsername() + DELIMITER + p.getPassword() + ",Patient");
            }

        } catch (IOException e) {
            System.out.println("Error saving users.");
        }
    }

    public static void loadAllData() {
        clearData();   
        loadDoctors();
        loadPatients();
        loadAppointments();
    }

        private static void clearData() {
        HospitalSystem.getDoctors().clear();
        HospitalSystem.getPatients().clear();
        HospitalSystem.getAppointments().clear();
    }
        
    private static void loadDoctors() {
       try (BufferedReader reader = new BufferedReader(new FileReader(DOCTORS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length < 6) continue;
                Doctor doctor = new Doctor(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim(),
                        data[5].trim()
                );
                HospitalSystem.getDoctors().add(doctor);
            }
        } catch (IOException e) {
            System.out.println("Error loading doctors.");
        }
    }    
      
    private static void loadPatients() {
        try (BufferedReader reader = new BufferedReader(new FileReader(PATIENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length < 7) continue;
                Patient patient = new Patient(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        Integer.parseInt(data[4].trim()),
                        data[5].trim()
                );
                if (!data[6].trim().equals("null")) {
                    for (Doctor d : HospitalSystem.getDoctors()) {
                        if (d.getIDdoctor().equals(data[6].trim())) {
                            patient.setAssigneddoctor(d);
                            break;
                        }
                    }
                }
                HospitalSystem.getPatients().add(patient);
            }
        } catch (IOException e) {
            System.out.println("Error loading patients.");
        }
    }
    
       
    private static void loadAppointments() {
        try (BufferedReader reader = new BufferedReader(new FileReader(APPOINTMENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(DELIMITER);
                if (data.length < 5) continue;
                Appointment appointment = new Appointment(
                        data[0].trim(),
                        data[1].trim(),
                        data[2].trim(),
                        data[3].trim(),
                        data[4].trim()
                );
                HospitalSystem.getAppointments().add(appointment);
            }
        } catch (IOException e) {
            System.out.println("Error loading appointments.");
        }
    } 
}
