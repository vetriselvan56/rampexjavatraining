package Day8;
import java.util.Arrays;
public class Arrayreverse {

    public static void main(String[] args){

        int [] num ={1,2,3,4};
        int temp = 0;
        num[0] = num[3];
        num[3] = temp;
        System.out.println(Arrays.toString(num));
    }
}
