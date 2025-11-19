package Project;


// ================== Manager class =====================
public class Manager extends Person{

    Manager(String employeeName, String employeeId ,String employeePassword, String employeeEmail , double employeeSalary , String employeeRole){
        super(employeeName, employeeId, employeePassword, employeeEmail, employeeSalary, employeeRole);
    }

    String displayManagerDetails(){
        // ================== display managers =========================
        return String.format(
            "| %-12s | %-10s | %-18s | %-26s | %-9s | %-8s |\n",
            employeeName,
            employeeId,
            employeePassword,
            employeeEmail,
            employeeSalary,
            employeeRole);
    }

}
// ================= Manager class =======================

