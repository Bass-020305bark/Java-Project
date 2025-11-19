package Project;

// Person class
public class Person{

    String employeeName,employeeId,employeePassword,employeeEmail,employeeRole;
    double employeeSalary;
    
    // ================== constructor =============================
    Person(String employeeName, String employeeId ,String employeePassword, String employeeEmail , double employeeSalary , String employeeRole){
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.employeePassword = employeePassword;
        this.employeeEmail = employeeEmail;
        this.employeeSalary = employeeSalary;
        this.employeeRole = employeeRole;
    }
// ============================== display person =================
     String displayPersonDetails(){
        return String.format(
            "| %-12s | %-10s | %-18s | %-26s | %-9s | %-8s ",
            employeeName,
            employeeId,
            employeePassword,
            employeeEmail,
            employeeSalary,
            employeeRole
    );
    }
}
// ================== Person class =========================
