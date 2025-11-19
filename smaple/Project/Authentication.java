package Project;
import java.io.BufferedReader;
import java.io.FileReader;

// =================== Authentication start =====================
public class Authentication {

    String employeeId , password;
    Authentication(String employeeId , String password){
        this.employeeId = employeeId;
        this.password = password;
    }

    FileReader fr = null;
    BufferedReader br = null;
    String str[];

    // =============== check valid user =======================

    boolean checkEmployee(String FULL_PATH,String employeeId,String password){
        
        try{
            fr = new FileReader(FULL_PATH);
            br = new BufferedReader(fr);
            String line = br.readLine();
            while (line!=null) {
                str = line.split(",");
                if(str[1].equals(employeeId) && new Decryption(str[2]).decrypPassword().equals(password)){
                    return true;
                }
                line = br.readLine();
            }
            return false;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    // ========================= Find employee role ==========================

    String getRoleOfTheEmployee(String FULL_PATH,String employeeId,String password){
        String role = "";
        try{// Decrypt password

            fr = new FileReader(FULL_PATH);
            br = new BufferedReader(fr);
            String line = br.readLine();
            while (line!=null) {
                str = line.split(",");
                if(str[1].equals(employeeId) && new Decryption(str[2]).decrypPassword().equals(password)){
                    role = str[5];
                    break;
                }
                line = br.readLine();
            }
            return role;
        }
        catch(Exception e){
            System.out.println(e.getMessage());
            return role;
        }
        
    }

}
// ==================== Authentication end =============================
