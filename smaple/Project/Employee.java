package Project;

// ======================== Employee class ===========================
public class Employee extends Person{

    String assignedManager;

    // =============== constructor ==================
    Employee(String employeeName, String employeeId ,String employeePassword, String employeeEmail , double employeeSalary , String employeeRole ,String assignedManager){
        super(employeeName, employeeId, employeePassword, employeeEmail, employeeSalary, employeeRole);
        this.assignedManager = assignedManager;
    }
    // ============= display employees =============
    String employeeDetails(){
        return displayPersonDetails()+ String.format(
            "| %-8s  |\n",assignedManager
            
    );
    }
}
// ============ Employee class ======================
