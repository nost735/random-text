import java.util.Random;

public class ColorfulText {
    public static void main(String[] args) throws InterruptedException {
        String text = "Hello, GitHub!";
        String[] colors = {"\u001B[31m", "\u001B[32m", "\u001B[33m", "\u001B[34m", "\u001B[35m", "\u001B[36m"};
        String reset = "\u001B[0m";
        Random rand = new Random();

        while (true) {
            StringBuilder sb = new StringBuilder();
            for (char c : text.toCharArray()) {
                sb.append(colors[rand.nextInt(colors.length)]).append(c);
            }
            System.out.print("\r" + sb + reset);
            Thread.sleep(300);
        }
    }
}
