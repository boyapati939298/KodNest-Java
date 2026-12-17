import java.util.*;

public class PassangerList {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        List<String> pass = new LinkedList<>();
        for (int i = 0;i<n;i++) {
            pass.add(scan.next());
        }
        //print the passanger list
        System.out.println(pass);

        //add the 1st passanger name
        pass.add(0,"yash");

        //add the last passanger name
        pass.add(pass.size(),"karan");

        //remove the 2nd passanger
        pass.remove(1);

        //remove the last passanger
        pass.remove(n-1);

        //ask the user forsanger name to  search in the list
        pass.contains(scan.next());

        //display whether the the passanger is exsist or not
        pass.indexOf(scan.next());

        //display the 1st passanger
        System.out.println(pass.get(0));

        // dispaly the last passanger name
        System.out.println(n-1);
        
        //display the total no.of passangers
        System.out.println(pass.size());

        System.out.println(pass);


    }
}
