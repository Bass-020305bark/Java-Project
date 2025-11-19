package Project;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

// ==================== HR class ========================
public class HR extends Person{


    ArrayList <Employee> employees = new ArrayList<>();
    ArrayList <Manager> managers = new ArrayList<>();
    int id = 101;
    static double hikeAmount = 50000;
    

    HR(String employeeName, String employeeId ,String employeePassword, String employeeEmail , double employeeSalary , String employeeRole){
        super(employeeName, employeeId, employeePassword, employeeEmail, employeeSalary, employeeRole);
    }

    void addData(Employee e){
        // =============================== add employee details ==================================
        FileWriter fw = null;
        BufferedWriter bw = null;
        try{
            fw = new FileWriter("Project/EmployeeDetails/EmployeeLists.csv",true);
            bw = new BufferedWriter(fw);
            bw.write(e.employeeName+","+e.employeeId+","+new Encryption(e.employeePassword).encryptPassword()+","+e.employeeEmail+","+e.employeeSalary+","+e.employeeRole+","+e.assignedManager+"\n");
        }
        catch(Exception err){
            System.out.println(err.getMessage());
        }
        finally{
            try {
                bw.close();
            } catch (Exception err) {
                System.out.println(err.getMessage());
            }
        }

    }

    void addData(Manager m){
        // ============================= add manager details ===================================
        FileWriter fw = null;
        BufferedWriter bw = null;
        try{
            fw = new FileWriter("Project/EmployeeDetails/EmployeeLists.csv",true);
            bw = new BufferedWriter(fw);
            bw.write(m.employeeName+","+m.employeeId+","+new Encryption(m.employeePassword).encryptPassword()+","+m.employeeEmail+","+m.employeeSalary+","+m.employeeRole+"\n");
        }
        catch(Exception err){
            System.out.println(err.getMessage());
        }
        finally{
            try {
                bw.close();
            } catch (Exception err) {
                System.out.println(err.getMessage());
            }
        }
    }

    void toStoreEmployeeDetailsToArray(){
        // ================================== Store employees to array ====================================
        employees.clear();
        FileReader fr = null;
        BufferedReader br = null;
        String str[];
        try{
            fr = new FileReader("Project/EmployeeDetails/EmployeeLists.csv");
            br = new BufferedReader(fr);
            String line = br.readLine();
            while(line!=null){
                str = line.split(",");
                if(str[5].equals("employee")) employees.add(new Employee(str[0], str[1], new Decryption(str[2]).decrypPassword(), str[3], Double.parseDouble(str[4]), str[5],str[6]));
                line = br.readLine();
            }
        }
        catch(Exception err){
            System.out.println(err.getMessage());
        }
        finally{
            try {
                br.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    void toStoreManagerDetailsToArray(){
        // =================================== Store managers to array =============================
        managers.clear();
        FileReader fr = null;
        BufferedReader br = null;
        String str[];
        try{
            fr = new FileReader("Project/EmployeeDetails/EmployeeLists.csv");
            br = new BufferedReader(fr);
            String line = br.readLine();
            while(line!=null){
                str = line.split(",");
                if(str[5].equals("manager")) managers.add(new Manager(str[0], str[1], new Decryption(str[2]).decrypPassword(), str[3], Double.parseDouble(str[4]), str[5]));
                line = br.readLine();
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            try {
                br.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

//  ==================== display all Employees ===========================
    String displayAllEmployess(){
        String list = "";

        String line = "------------------------------------------------------------------------------------------------------------------";
        list += line + "\n";

        list += String.format(
                "| %-12s | %-10s | %-18s | %-26s | %-9s | %-8s | %-9s |\n",
                "EmployeeName", "EmployeeId", "Password", "Email", "Salary", "Role", "ManagerId");
        list += line + "\n";

        for (Employee e : employees) {
            if (e == null) break;
            list += e.employeeDetails();
            list += line + "\n";
        }

    return employees.size() != 0 ? "\n" + list + "\n" : "\nEmpty!!!\n";

}

    String displayAllManagers(){
        //  ==================== display all managers ===========================
        String list = "";

        String line = "------------------------------------------------------------------------------------------------------";
        list += line + "\n";

        list += String.format(
                "| %-12s | %-10s | %-18s | %-26s | %-9s | %-8s |\n",
                "EmployeeName", "EmployeeId", "Password", "Email", "Salary", "Role");
        list += line + "\n";

        for(Manager m:managers){
            if (m == null) break;
            list += m.displayManagerDetails();
            list += line + "\n";
        }

    return managers.size() != 0 ? "\n" + list + "\n" : "\nEmpty!!!\n";
    }

    boolean checkManagerId(String managerId){
        // ======================== to assign managers =============================
        boolean chkManager = false;
        for(Manager m : managers){
            if(m==null) break;
            if(m.employeeId.equals(managerId)) chkManager = true;
        }
        return chkManager ? true : false;
    }

    boolean checkEmployeeId(String empId){

        boolean chkEmployee = false;
        for(Employee e:employees){
            if(e==null) break;
            if(e.employeeId.equals(empId)){
                chkEmployee = true;
            }
        }

        return chkEmployee ? true : false;
    }

    void assignManager(String empId, String mangId){
        for(Employee e:employees){
            if(e==null) break;
            if(e.employeeId.equals(empId)){
                e.assignedManager = mangId;
            }
        }
    }

    void emptyFile(String PATH){
        // ====================== empty file ========================
        try{
            FileWriter fw = new FileWriter(PATH,false);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("");
            bw.close();
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    void updateAssignTheFileValues(){
        // ============================== update file =============================
        FileWriter fw = null;
        BufferedWriter bw = null;
        try{
            fw = new FileWriter("Project/EmployeeDetails/EmployeeLists.csv",true);
            bw = new BufferedWriter(fw);
            for(Manager m:managers){
                if(m==null) break;
                bw.write(m.employeeName+","+m.employeeId+","+new Encryption(m.employeePassword).encryptPassword()+","+m.employeeEmail+","+m.employeeSalary+","+m.employeeRole+"\n");
            }
            for(Employee e:employees){
                bw.write(e.employeeName+","+e.employeeId+","+new Encryption(e.employeePassword).encryptPassword()+","+e.employeeEmail+","+e.employeeSalary+","+e.employeeRole+","+e.assignedManager+"\n");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
        finally{
            try {
                bw.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    void checkDuplicateId(){
        // ====================== check duplicate ID =========================
        FileReader fr = null;
        BufferedReader br = null;
        try{
            fr = new FileReader("Project/EmployeeDetails/EmployeeLists.csv");
            br = new BufferedReader(fr);
            String line = br.readLine();
            String str[];
            while(line!=null){
                str = line.split(",");
                String[] val = str[1].split("-");
                if(Integer.parseInt(val[1])>=id){
                    id = Integer.parseInt(val[1])+1;
                }
                line = br.readLine();
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    String generatePassword(String name){
        // ============== generate password ================
        return "zttk"+id+name.replaceAll(" ", "");
    }

    String generateMail(String name){
        // =============== generate mail ===================
        return name.replaceAll(" ", "")+id+"@zohocorp.com";
    }

    String generateId(){
        // ==================== generate emp ID ====================
        return "zttk-"+id;
    }

    // ====================== find available managers ===========================
    String availableManagers(){
        String list = "";
        for(int i = 0 ; i < managers.size() ; i++){
            if(managers.get(i)==null) break;
            list+="Name : "+managers.get(i).employeeName+" || ID : "+managers.get(i).employeeId+"\n\n";
        }
        return list;
    }

    // ======================= find available employees =======================
    String availableEmployees(){
        String list = "";
        for(int i = 0 ; i < employees.size() ; i++){
            if(employees.get(i)==null) break;
            list+="Name : "+employees.get(i).employeeName+" || ID : "+employees.get(i).employeeId+"\n\n";
        }
        return list;
    }

    //  ========================== add hike to employee ===========================
    void addHike(float hike,String empId){

        for(Employee e:employees){
            if(e==null) break;
            if(e.employeeId.equals(empId)){
                double val = Math.floor((hike/100)*hikeAmount);
                e.employeeSalary+=val;
                System.out.println("\nHike added successfully!!\n");
                System.out.println("------------------------------\n");
                break;
            }
        }
    }

    // ======================= get employee details ===========================
    String getEmployee(String employeeID){

        String list = "";
        for(Employee e:employees){
            if(e == null) break;
            if(e.employeeId.equals(employeeID)){
                list = e.employeeDetails()+"\n\n";
            }
        }
        return list.length()!=0 ? "\n"+list : "\nThe give employee is not available!!\n";
    }

    // ===================== Update password ==========================
    String updatePassword(String empId , String password){
        
        boolean check = false;
        for(Employee e:employees){
            if(e == null) break;
            if(e.employeeId.equals(empId)){
                e.employeePassword = password;
                System.out.println(e.employeePassword);
                check = true;
            }
        }
        return  check ? "\nPassword updated successfully\n" : "\nPassword not added successfully!!\n";
    }


    // ================= Update username =========================
    String updateUserName(String empId , String name){
        
        boolean check = false;
        for(Employee e:employees){
            if(e == null) break;
            if(e.employeeId.equals(empId)){
                e.employeeName = name;
                check = true;
            }
        }
        return  check ? "\nUser name updated successfully\n" : "\nUser name not added successfully!!\n";
    }

    // ====================== Remove employee ===========================
    String removeEmployee(String empId){
        boolean check = false;
        for(int i = 0 ; i < employees.size() ; i++){

            if(employees.get(i)==null) break;
            if(employees.get(i).employeeId.equals(empId)){
                check = true;
                employees.remove(i);
                break;
            }
            
        }
        return  check ? "\nEmployee deleted successfully\n" : "\nEmployee not available!!\n";
    }


    // ================ remove manager ==================
    String removeManager(String empId){
        boolean check = false;
        for(int i = 0 ; i < managers.size() ; i++){

            if(managers.get(i)==null) break;
            if(managers.get(i).employeeId.equals(empId)){
                check = true;
                managers.remove(i);
                break;
            }
            
        }
        return  check ? "\nManager deleted successfully\n" : "\nManager not available!!\n";
    }

    // =============== Find manager name ===================
    String findManagerName(String managerId){

        String managerName = "";
        for(Manager m:managers){
            if(m==null) break;
            if(m.employeeId.equals(managerId)){
                managerName = m.employeeName;
                break;
            }
        }
        return managerName;
    }

    // ==================== Find employee name ===========================
    String findEmployeeName(String empId){
        String eName ="";
        for(Employee e:employees){
            if(e==null) break;
            if(e.employeeId.equals(empId)){
                eName = e.employeeName;
                break;
            }
        }
        return eName;
    }

    // ======================= find manager id =================================
    String findManagerId(String empId){
        String mId = "";
        for(Employee e:employees){
            if(e==null) break;
            if(e.employeeId.equals(empId)){
                mId = e.assignedManager;
            }
        }
        return mId;
    }



}
// ======================== HR class ===================
