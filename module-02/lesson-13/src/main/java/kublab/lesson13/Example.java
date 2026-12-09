package kublab.lesson13;

public class Example {
    public static void main(String[] args) throws Exception {
        int[][] seats = {{1, 0}, {1, 1, 0}};
        for (int row = 0; row < seats.length; row++) {
            int freeSeats = 0;
            for (int seat : seats[row]) {
                if (seat == 0) freeSeats++;
            }
            System.out.println("Ряд " + row + ": " + freeSeats);
        }
    }
}
