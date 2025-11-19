package Project;


// ================ Decrypt password ===================
public class Decryption{

    String decryptText;
    Decryption(String password){
        // ================ Decryption ====================
        char ch,subCh;
        int decryptValue;
        String decryptText = "";
        for(int i = 0 ; i < password.length() ; i++){
            ch = (char) password.charAt(i);
            decryptValue = ch-10*2;
            subCh = (char) decryptValue;
            decryptText+=subCh;
        }
        this.decryptText = decryptText;
    }

    String decrypPassword(){
        // ================== get decrypt password ==================
        return decryptText;
    }

}
// ============= Decrypt password ======================
