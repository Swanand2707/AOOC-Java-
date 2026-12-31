public class StudentMarks {

    public static void main(String[] args) {

        int[] marks = {87, -1, 12, 40, 95};

        // Finding grade of first mark

        int firstMark = marks[0];
        char grade;

        if (firstMark >= 90) {
            grade = 'A';
        }
        else if (firstMark >= 80) {
            grade = 'B';
        }
        else if (firstMark >= 70) {
            grade = 'C';
        }
        else if (firstMark >= 60) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }

        System.out.println("First Mark: " + firstMark);

        switch (grade) {

            case 'A':
                System.out.println("Grade: A - Excellent");
                break;

            case 'B':
                System.out.println("Grade: B - Very Good");
                break;

            case 'C':
                System.out.println("Grade: C - Good");
                break;

            case 'D':
                System.out.println("Grade: D - Average");
                break;

            default:
                System.out.println("Grade: F - Fail");
        }

        // Scanning marks using for loop

        System.out.println("\nValid Marks:");

        scan:
        for (int i = 0; i < marks.length; i++) {

            if (marks[i] < 0) {
                continue;
            }

            if (marks[i] < 50) {
                break scan;
            }

            System.out.println(marks[i]);
        }

        // Counting total samples using while loop

        int i = 0;
        int total = 0;

        while (i < marks.length) {

            total++;
            i++;

        }

        System.out.println("\nTotal Samples: " + total);

        // Counting non-negative samples using do-while

        int j = 0;
        int valid = 0;

        if (marks.length > 0) {

            do {

                if (marks[j] >= 0) {
                    valid++;
                }

                j++;

            } while (j < marks.length);

        }

        System.out.println("Non-negative Samples: " + valid);

    }
}
