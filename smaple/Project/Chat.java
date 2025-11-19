package Project;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class Chat {

    ArrayList<FeedBack> feedList = new ArrayList<>();
    
    // create chat folder
    void CreateChatFolder(){

        try{
            File file =  new File("Project/Chats");
            if(file.exists()){
                System.out.println("Folder already exists!!!");
            }
            else{
                file.mkdir();
                System.out.println("Folder created successfully");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    // create chat file
    void createChatFile(){
        try{
            File file =  new File("Project/Chats/chat.csv");
            if(file.exists()){
                System.out.println("File already exists!!!");
            }
            else{
                file.createNewFile();
                System.out.println("File created successfully");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    // void add feedBacks to file
    void addFeeds(FeedBack fb){

        FileWriter fw = null;
        BufferedWriter bw = null;
        try {
            fw = new FileWriter("Project/Chats/chat.csv",true);
            bw = new BufferedWriter(fw);
            bw.write(fb.empId+","+fb.employeeFeedBack+","+fb.managerId+","+fb.employeeName+","+fb.managerName+","+fb.role+"\n");
        } catch (Exception e) {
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

    // to store the feeds to array
    void toStoreTheFeedsToFeeArray(){

        feedList.clear();
        FileReader fr = null;
        BufferedReader br = null;
        try{
            fr = new FileReader("Project/Chats/chat.csv");
            br = new BufferedReader(fr);
            String line = br.readLine();
            String str[];
            while(line!=null){
                str = line.split(",");
                feedList.add(new FeedBack(str[1], str[0], str[2], str[3],str[4],str[5]));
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

    // show manager feeds
    String showManagerFeeds(String id){
        String list = "";
        for(FeedBack fl:feedList){
            if(fl==null) break;
            if(fl.managerId.equals(id)&&(fl.role.equals("employee") || fl.role.equals("hr"))){
                list+=fl.employeeName+" - "+fl.employeeFeedBack+"\n";
            }
        }

        return list.length()!=0 ? "\n"+list+"\n" : "\nNo feeds!!\n";
    }

    // show employee feeds
    String showEmployeeFeeds(String id){
        String list = "";
        for(FeedBack fl:feedList){
            if(fl==null) break;
            if(fl.empId.equals(id)&&fl.role.equals("manager")){
                list+=fl.managerName+" - "+fl.employeeFeedBack+"\n";
            }
        }

        return list.length()!=0 ? "\n"+list+"\n" : "\nNo feeds!!\n";
    }

}
