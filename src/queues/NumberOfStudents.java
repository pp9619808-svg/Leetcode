package queues;

public class NumberOfStudents {

    public static int countStudents(int[] students, int[] sandwiches) {
        int n = students.length;
        int zero = 0;
        int one = 0;
        for (int s : students) {
            if (s == 0) zero++;
            else one++;
        }
        for (int i = 0; i < sandwiches.length; i++) {
            if (sandwiches[i] == 0) {
                if (zero == 0) {
                    return students.length - i;
                }
                zero--;
            } else {
                if (one == 0) {
                    return sandwiches.length - i;
                }
                one--;
            }
        }
        return 0;

    }
    public int CountStudents(int[] students, int[] sandwiches) {
        int[] counts = new int[2];
        for (int student : students) counts[student]++;

        int remaining = sandwiches.length;
        for (int sandwich : sandwiches) {
            if (counts[sandwich] == 0) break;
            if (remaining-- == 0) break;
            counts[sandwich]--;
        }
        return 0;}
    

    public static void main(String[] args) {
        int[] students = {1, 1, 0, 0};
        int[] sandwiches = {0, 1, 0, 1};
        System.out.println(countStudents(students, sandwiches));

    }
}