public class RabbitProblem {

    public static void main(String[] args) {

        int count = 2;

        for (int i = 1; i <= 9; i++) {
            System.out.println("Month " + i + " = " + count + " rabbits");
            count += count;
        }
    }
}