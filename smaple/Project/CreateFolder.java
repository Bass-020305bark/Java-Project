package Project;
import java.io.File;


// =============== Folder and file creation ======================
class CreateFolder{

    String folderName , fileName;
    String FULL_PATH;

    CreateFolder(String folderName,String fileName){
        this.folderName = folderName;
        this.fileName = fileName;
        FULL_PATH = folderName+"/"+fileName;
    }
    
    void folderCreation(){
        // ================= Folder creation =======================
        try{
            File file = new File(folderName);
            if(file.exists()){
                System.out.println("Folder already exists");
            }
            else{
                file.mkdir();
                System.out.println("Folder created successfully!");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    void createFile(){
        // ====================== File creation ============================
        try{
            File file = new File(FULL_PATH);
            if(file.exists()){
                System.out.println("File already exists");
            }
            else{
                file.createNewFile();
                System.out.println("File created successfully!");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    
    String getFullPath(){
        // ================= get file full path ====================
        return FULL_PATH;
    }


}
// ================= Folder and file creation =====================

