import java.util.*;

class ArrayL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> name = new ArrayList<String>();

        for (int i = 0;i<n;i++) {
            
            name.add(sc.next());
        }
        for (String x: name) {
            System.out.println(x);
        }
        sc.close();
    }
}