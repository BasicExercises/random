import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;

public class 隨機{
    public static void main(String[] args)throws InterruptedException{
        ArrayList <Integer> question = new ArrayList<>();
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        System.out.print("請輸入組別數:");
        int group = scanner.nextInt();
        System.out.println("");

        for(int i = 1; i <= group; i++){
            question.add(i);
        }

        //隨機選樹
        //刪除此題號
        //陣列中對應的位置是題號
        
        for(int i = 1; i<=group ; i++){
            int Q = random.nextInt(0,group-i+1);
            System.out.printf("第%d組 : 第%d題\n",i,question.get(Q));
            Thread.sleep(300);
            question.remove(Q);
        }

        scanner.close();
    }
}