public class MedicalRecord {
    int recordId;
    String patientName;
    String dateOfVisit;
    String diagnosis;

    public void inputRecordDetails(int id, String name, String date, String diagnosis){
        this.recordId = id;
        this.patientName = name;
        this.dateOfVisit = date;
        this.diagnosis = diagnosis;
    }

    public void displayRecord(){
        System.out.println("Patient Name : " + this.patientName);
        System.out.println("Patient ID : " + this.recordId);
        System.out.println("Date of Visit : " + this.dateOfVisit);
        System.out.println("Diagnosis : " + this.diagnosis);
    }

    public static void main(String[] args) {
        InPatientRecord patient1 = new InPatientRecord(1, "Karthik", "22/12/2025", "HIV", 12, 2, 1100);
        OutPatientRecord patient2 = new OutPatientRecord(2,"Bhuvanesh", "29/06/2021", "Cancer", "Nadimuthu", 2000);

        patient1.displayRecord();
        patient2.displayRecord();
    }
}

class InPatientRecord extends MedicalRecord{
    int roomNumber;
    int numberOfDaysAdmitted;
    double roomCharges;

    InPatientRecord(int id, String name, String date, String diagnosis, int roomNumber,int days, double roomCharges){
        inputRecordDetails(id, name, date, diagnosis);
        this.roomNumber = roomNumber;
        this.numberOfDaysAdmitted = days;
        this.roomCharges = roomCharges;
    }

    public double totalCharges(){
        return roomCharges * numberOfDaysAdmitted;
    }

    @Override
    public void displayRecord(){
        System.out.println("---------In Patient Record---------");
        super.displayRecord();
        System.out.println("Room Charges : Rs." + this.totalCharges());
        System.out.println();
    }

}

class OutPatientRecord extends MedicalRecord{
    String doctorName;
    double consultationFee;

    OutPatientRecord(int id, String name, String date, String diagnosis, String doctorName, double fee){
        inputRecordDetails(id, name, date, diagnosis);
        this.doctorName = doctorName;
        this.consultationFee = fee;
    }
    @Override
    public void displayRecord(){
        System.out.println("---------Out Patient Record---------");
        super.displayRecord();
        System.out.println("Doctor name : " + this.doctorName);
        System.out.println("Consultation Fee : " + this.consultationFee);
        System.out.println();
    }
}
