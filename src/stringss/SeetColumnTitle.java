package stringss;

public class SeetColumnTitle {
    public String convertToTitle(int columnNumber) {

        StringBuilder result = new StringBuilder();

        while (columnNumber > 0) {

            columnNumber--; // important

            int rem = columnNumber % 26;

            result.append((char)('A' + rem));

            columnNumber /= 26;
        }

        return result.reverse().toString();
    }
    public static void main(String[] args) {

        int n = 28;

        SeetColumnTitle obj = new SeetColumnTitle();
        System.out.println(obj.convertToTitle(n));
    }
}

