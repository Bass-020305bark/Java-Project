package Project;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

// ==================== FindTeamEmployees class =========================

public class FindTeamEmployees {

    ArrayList<Employee> teamEmployees = new ArrayList<>();

    void addTeamEmployees(String managerId){
        // ================== addTeam employees ========================
        teamEmployees.clear();
        FileReader fr = null;
        BufferedReader br = null;
        String str[];
        try{
            fr = new FileReader("Project/EmployeeDetails/EmployeeLists.csv");
            br = new BufferedReader(fr);
            String line = br.readLine();
            while(line!=null){
                str = line.split(",");
                if(str[5].equals("employee")){
                    if(str[6].equals(managerId)) teamEmployees.add(new Employee(str[0], str[1], new Decryption(str[2]).decrypPassword(), str[3], Double.parseDouble(str[4]), str[5],str[6]));
                }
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

    String displayTeamEmployees(){
        // ==================== display all team employees =========================
        String list = "";

        String line = "------------------------------------------------------------------------------------------------------------------";
        list += line + "\n";

        list += String.format(
                "| %-12s | %-10s | %-18s | %-26s | %-9s | %-8s | %-9s |\n",
                "EmployeeName", "EmployeeId", "Password", "Email", "Salary", "Role", "ManagerId");
        list += line + "\n";

        for (Employee e : teamEmployees) {
            if (e == null) break;
            list += e.employeeDetails();
            list += line + "\n";
        }
        return list.length()!=0 ? "\n"+list+"\n" : "\nEmpty!!!\n";
    }

    // ========================== check team employeee ===============================
    boolean checkTeamEmployee(String empId){
        boolean checkTE = false;
        for(Employee e : teamEmployees){
            if (e == null) break;
            if(e.employeeId.equals(empId)){
                checkTE = true;
                break;
            }
        }
        return checkTE ? true : false;
    }

    String provideHikeToEmployee(){
        // ========================== display all team employees =========================
        String list = "";
        for(int i = 0 ; i<teamEmployees.size() ; i++){
            if(teamEmployees.get(i)==null) break;
            list+=(i+1)+". Name : "+teamEmployees.get(i).employeeName+" || ID : "+teamEmployees.get(i).employeeId+"\n\n";
        }
        return list.length()!=0 ? "\n"+list+"\n" : "\nEmpty!!!\n";
    }

    // ============== Find team employee id =============================

    String findTeamEmployeeId(int choice){
        try {
            return teamEmployees.get(choice-1).employeeId;
        } catch (Exception e) {
            return "Invalid choice!!";
        }
    }

}

//FindTeamEmployees class

