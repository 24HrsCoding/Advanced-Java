package AdvanceJava;


    public class Q2 {
        public static void main(String[] args) {
            if (args.length < 3) {
                System.out.println("Please provide 3 subject marks as command line arguments.");
                return;
            }

            try {
                int m1 = Integer.parseInt(args[0]);
                int m2 = Integer.parseInt(args[1]);
                int m3 = Integer.parseInt(args[2]);

                double avg = (m1 + m2 + m3) / 3.0;

                System.out.println("Average Marks = " + avg);

                if (avg >= 40) {
                    System.out.println("Pass");
                } else {
                    System.out.println("Fail");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter valid integer marks.");
            }
        }
    }

