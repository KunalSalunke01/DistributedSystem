import java.util.*;

public class Berkeley {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        Date d = new Date();

        // Server time
        int sh = d.getHours();
        int sm = d.getMinutes();
        int ss = d.getSeconds();

        int server = sh * 3600 + sm * 60 + ss;

        System.out.println("Enter number of nodes:");
        int n = sc.nextInt();

        int node[] = new int[n];
        int diff[] = new int[n];

        // Input node times
        for (int i = 0; i < n; i++) {

            System.out.println("Enter time for Node " + (i + 1));

            System.out.print("Hours: ");
            int h = sc.nextInt();

            System.out.print("Minutes: ");
            int m = sc.nextInt();

            System.out.print("Seconds: ");
            int s = sc.nextInt();

            node[i] = h * 3600 + m * 60 + s;
        }

        int sum = 0;

        // Calculate differences
        for (int i = 0; i < n; i++) {

            System.out.println("Time Server sent time "+ sh + " : " + sm + " : " + ss+ " to node " + (i + 1));

            diff[i] = server - node[i];

            System.out.println("Node " + (i + 1)+ " sent time difference of "+ diff[i] + " to Time Server.");

            sum += diff[i];
        }

        // Average difference
        int avg = sum / (n + 1);

        System.out.println("The average of all time differences is " + avg);

        // Synchronize server
        int syncServer = server + avg;

        int h = syncServer / 3600;
        int m = (syncServer % 3600) / 60;
        int s = syncServer % 60;

        System.out.println("\nThe synchronized clocks are:");

        System.out.println("Time Server ---> "+ h + " : " + m + " : " + s);

        // Synchronize each node separately
        for (int i = 0; i < n; i++) {

            int syncNode = node[i] + diff[i] + avg;

            int nh = syncNode / 3600;
            int nm = (syncNode % 3600) / 60;
            int ns = syncNode % 60;

            System.out.println("Node " + (i + 1)+ " ---> "+ nh + " : " + nm + " : " + ns);
        }

        sc.close();
    }
}