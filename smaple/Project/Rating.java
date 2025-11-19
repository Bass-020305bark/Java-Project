package Project;
import java.util.ArrayList;

public class Rating {

    String empId;
    int rate;
    ArrayList<Integer> rating = new ArrayList<>();

    Rating(String empId,int rate){
        this.empId = empId;
        this.rate = rate;
        rating.add(rate);
    }
}
