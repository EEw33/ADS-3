import Task1.AnagramSort;
import Task2.KSmallest;
import Task3.Median;
import Task4.ShippingCapacity;

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the task number:");
    int n = sc.nextInt();
    switch (n){
        case 1:
            new AnagramSort().run();
            break;
        case 2:
            new KSmallest().run();
            break;
        case 3:
            new Median().run();
            break;
        case 4:
            new ShippingCapacity().run();
            break;
        default:
            System.out.println("Invalid input");
            break;
    }
}