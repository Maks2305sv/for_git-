import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int i =201;
//        while (i>200){
//            if (i%17==0){
//                System.out.println(i);
//                break;
//            }
//            i++;
//
//        }



//        int a =1000;
//        int b = 0;
//        boolean flag=false;
//        while (0.02*a<=30){
//            a+= (int) (0.02*a);
//            b++;
//            if ((a>=1200)&&(flag==false)){
//                System.out.println("Вклад превысил 1200 через столько месяцев: "+b);
//                flag=true;
//            }
//        }
//        System.out.println("Через столько месяцев ставка превысит 30 руб: "+b);







        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=i;j++){
                System.out.println(i+" ");
            }
            System.out.println();
        }


















    }
}