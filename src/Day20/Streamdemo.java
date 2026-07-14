package Day20;

import java.util.Arrays;

public class Streamdemo {
    string void main (String[] args) {

        int [] arr = {4,3,5,7,8,2,1,9,10,6};

        Arrays.stream(arr).filter((int n)->n%2==0);
    }
}
