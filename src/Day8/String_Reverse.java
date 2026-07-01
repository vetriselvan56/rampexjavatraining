package Day8;
import java.util.Arrays;

class String_Reverse {

        public static void main(String[] args) {

            String [] menu = {"veg","non.veg","sweet","beverages"};

            String [] m1 = new String[menu.length];

            for (int i=0; i<menu.length;i++) {

                m1 [i] = menu[menu.length -1-i];
            }

            System.out.println(Arrays.toString(m1));
        }
    }

