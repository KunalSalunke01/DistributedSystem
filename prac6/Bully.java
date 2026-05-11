import java.util.*;

public class Bully {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of processes:");
        int n = sc.nextInt();

        int p[] = new int[n];

        // All processes active
        for (int i = 0; i < n; i++)
            p[i] = 1;

        int coord = n;

        while (true) {

            System.out.println("\n1.Crash 2.Recover 3.Coordinator 4.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.println("Enter process to crash:");
                    int crash = sc.nextInt();

                    if (p[crash - 1] == 0) {
                        System.out.println("Process already crashed");
                        break;
                    }

                    p[crash - 1] = 0;
                    System.out.println("Process "+ crash+ " crashed");

                    // If coordinator crashes
                    if (coord == crash) {

                        System.out.println("\nCoordinator crashed!");
                        System.out.println("Election started");

                        for (int i = n - 1; i >= 0; i--) {

                            if (p[i] == 1) {
                                coord = i + 1;
                                System.out.println("Process "+ coord+ " becomes new coordinator");
                                break;
                            }
                        }
                    }

                    break;

                case 2:

                    System.out.println("Enter process to recover:");
                    int rec = sc.nextInt();

                    if (p[rec - 1] == 1) {

                        System.out.println("Process already active");
                        break;
                    }

                    p[rec - 1] = 1;
                    System.out.println("Process "+ rec+ " recovered");

                    // Higher ID becomes coordinator
                    if (rec > coord) {
                        coord = rec;
                        System.out.println("Process "+ coord+ " becomes new coordinator");
                    }

                    break;

                case 3:

                    System.out.println("Current Coordinator is "+ coord);

                    break;

                case 4:

                    System.out.println("Program terminated");
                    System.exit(0);
            }
        }
    }
}