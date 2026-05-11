import java.util.Scanner;

class Process {
    int id;
    int flag = 0;
    String state = "active";
}

public class Ring {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of processes:");
        int n = sc.nextInt();
        Process p[] = new Process[n];

        // Input process IDs
        for (int i = 0; i < n; i++) {

            p[i] = new Process();

            System.out.println("Enter process id:");
            p[i].id = sc.nextInt();
        }

        // Sort IDs
        for (int i = 1; i <=n; i++) {
            for (int j = 0; j < n-i; j++) {

                if (p[j].id > p[j + 1].id) {

                    int temp = p[j].id;
                    p[j].id = p[j + 1].id;
                    p[j + 1].id = temp;
                }
            }
        }

        // Display processes
        System.out.println("\nProcesses are:");
        for (int i = 0; i < n; i++) {
            System.out.print("[" + i + "] " + p[i].id + " ");
        }

        // Highest ID = coordinator (failed)
        p[n - 1].state = "inactive";

        System.out.println("\nProcess "+ p[n - 1].id + " selected as coordinator");

        System.out.println("Process "+ p[n - 1].id + " has failed");

        while (true) {

            System.out.println("\n1.Election  2.Exit");
            int ch = sc.nextInt();

            if (ch == 2) {
                System.out.println("Program terminated");
                break;
            }

            for (int i = 0; i < n; i++)
                p[i].flag = 0;
            
            System.out.println("Enter initiator process index:");
            int init = sc.nextInt();
            // check process already failed
            if (p[init].state.equals("inactive")) {

                System.out.println("Process "+ p[init].id + " is failed/inactive");
                continue;
            }

            int temp = init + 1;
            int max = p[init].id;

            while (temp != init) {

                if (temp == n)
                    temp = 0;

                if (p[temp].state.equals("active")
                        && p[temp].flag == 0) {

                    System.out.println("Process "+ p[init].id + " sends message to "+ p[temp].id);

                    p[temp].flag = 1;

                    if (p[temp].id > max)
                        max = p[temp].id;

                    init = temp;
                }

                temp = (temp+1)%n;
            }

            System.out.println("\nProcess "+ max + " selected as new coordinator");

             // New coordinator fails
            for (int i = 0; i < n; i++) {

                if (p[i].id == max) {
                    p[i].state = "inactive";
                    System.out.println("Process "+ p[i].id + " has failed");
                }
            }
        }

        sc.close();
    }
}