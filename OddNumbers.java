
public class OddNumbers {
    public static void main(String[] args) {
        System.out.println("The first 100 odd numbers are:");
        
        int count = 0;
        int number = 1;
        
        while (count < 100) {
            System.out.print(number + " ");
            number += 2;
            count++;    
        }
        
        System.out.println();
    }
}

