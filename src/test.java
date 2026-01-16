import java.util.Scanner;

public class test {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int count = 0;
        int N =2;
        System.out.println(number + "So nguyen to dau tien la:");
        while(count<number){
            boolean isPrime = true;
            for(int i=2;i<=Math.sqrt(N);i++){
                if(N%i==0){
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(N + " ");
                count++;
            }

            N++;
        }
    }
}
