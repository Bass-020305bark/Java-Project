package Project;

public class PasswordCheck {
    boolean checkPassword(String password){
        String arr[] = {".*[a-z].*",".*[A-Z].*",".*[0-9].*",".*\\d.*",".*\\W.*"};
        int count = 0;
        for(String s:arr){
            if(password.matches(s)) count++;
        }
        return count < 5 || password.length() < 8 ? false : true;
    }
}
