package Project;



// =================== Encrypt password ====================
public class Encryption{

    String encryptText;
    Encryption(String password){
        // =============== Encryption ====================
        char ch,subCh;
        int encryptValue;
        String encryptText = "";
        for(int i = 0 ; i < password.length() ; i++){
            ch = (char) password.charAt(i);
            encryptValue = ch+10*2;
            subCh = (char) encryptValue;
            encryptText+=subCh;
        }
        this.encryptText = encryptText;
    }

    String encryptPassword(){
        // ================ get encrypt password ================
        return encryptText;
    }

}
// =================== Encrypt password =====================
