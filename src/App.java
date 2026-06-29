import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("nhap do dai canh 1: ");
        int side1 = Integer.parseInt(scanner.nextLine());

        System.out.print("nhap do dai canh 2: ");
        int side2 = Integer.parseInt(scanner.nextLine());

        System.out.print("nhap do dai canh 3: ");
        int side3 = Integer.parseInt(scanner.nextLine());

        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            System.out.print("ba canh khong tao thanh tam giac");
            return;
        }

        if (side1 == side2 && side2 == side3) {
            System.out.print("day la tam giac deu");
        } else if (side1 == side2 || side2 == side3 || side1 == side3) {
            System.out.print("day la tam giac can");
        } else if (side1 * side1 + side2 * side2 == side3 * side3 || side2 * side2 + side3 * side3 == side1 * side1
                || side1 * side1 + side3 * side3 == side2 * side2) {
            System.out.print("day la tam giac vuong");
        } else {
            System.out.print("day la tam giac thuong");
        }
    }
}
