public class NumberComparator {
    public static String compare(int a, int b) {
        if (a > b) return "greater";
        if (a < b) return "less";
        return "equal";
    }
}