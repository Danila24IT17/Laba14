import java.util.Scanner;
import java.util.regex.*;

class Main {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        Pattern pattern = Pattern.compile("\\b(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\.(\\d|\\d\\d|1\\d\\d|2[0-4]\\d|25[0-5])\\b");
        Matcher matcher = pattern.matcher(s);
        if (matcher.find()) {
            System.out.println("IP адрес найден: "+matcher.group());
        } else {
            System.out.println("IP адрес не найден");
        }
    }
}