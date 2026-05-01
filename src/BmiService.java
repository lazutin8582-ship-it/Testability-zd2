public class BmiService {

    public int calculate (double height, int weightKg){
        double index = weightKg/(height*height);
        return (int) index;


    }
}