import java.util.Scanner;


public class Main {
    public static int calculateCustoms(int weight, int cost){
        int totalPrice = cost / 100 + weight * 100;
        return totalPrice;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Здравствуйте! Введите цену товара (в рублях): ");
        int price = scanner.nextInt();
        System.out.print("Здравствуйте! Введите вес товара (в килограммах): ");
        int weight = scanner.nextInt();
        int result = calculateCustoms(weight,price);
        System.out.print("Размер пошлины в рублях составит: " + result);
    }
}
