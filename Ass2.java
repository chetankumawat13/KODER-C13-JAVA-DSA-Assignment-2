import java.util.*;

public class Ass2 {
    public static void main(String[] args){
        // int counter = 0;
        // while(counter < 100){
        //     System.out.println("chetan babu");
        //     counter++;
        // }

        // int counter = 1;
        // while(counter <=10){
        //     System.out.println(counter);
        //     counter++;
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.println("bta bhai kitne tak kru print");
        // int n = sc.nextInt();
        // int i = 1;
        // while(i <= n){
        //     System.out.println(i);
        //     i++;
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.println("bhai bta kitne no. tak ka sum du");
        // int n = sc.nextInt();
        // int i = 1;
        // int sum = 0;
        // while(i <= n){
        //     sum = sum + i;
        //     i++;
        // }
        // System.out.println(sum);

        // for(int i = 1; i <=4; i++){
        //     System.out.println("* * * *");
        // }

        // int n = 758439;
        // int rev = 0;
        // while(n >0){
        //     int lastdigit = n % 10;
        //     rev = (rev *10) + lastdigit;
        //     n = n/10;
        // }
        // System.out.println(rev);

        // int i = 0;
        // do{
        //     System.out.println("kaise ho dostooo");
        //     i++;
        // }while(i <0);

        //    for(int i = 1; i <=10; i++){
        //     if(i == 4){
        //         break;
        //     }
        //     System.out.println(i);
        //    }

        // Scanner sc = new Scanner(System.in);
        // do{
        //     int n = sc.nextInt();
        //     if(n % 10 == 0){
        //         break;
        //     }
        //     System.out.println(n);
        // }while(true);

        // for(int i = 1; i <= 10; i++){
        //     if(i ==5){
        //         continue;
        //     }
        //     System.out.println(i);
        // }

        // Scanner sc = new Scanner(System.in);
        // do{
        //     int n = sc.nextInt();
        //     if(n % 10 == 0){
        //         continue;
        //     }
        //     System.out.println(n);
        //     n++;
        // }while(true);

        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();

        // if(n == 2){
        //     System.out.println("n is prime");
        // }else{
        //     boolean isprime = true;
        //     for(int i = 2; i <=n-1; i++){
        //         if(n%i == 0){
        //             isprime = false;
        //         }
        //     }
        //     if(isprime == true){
        //         System.out.println("n is prime");
        //     }else{
        //         System.out.println("n is not prime");
        //     }
        // }

        // for( int i = 1; i <=4; i++){
        //     for(int j = 1; j <= i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // for(int i = 4; i>=1; i--){
        //     for(int j = 1; j <= i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // for(int i = 1; i <= 4; i++){
        //     for(int j = 1; j <= i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }

        // char ch = 'A';
        // for(int i = 1; i <=4; i++){
        //     for(int j = 1; j<=i; j++ ){
        //         System.out.print(ch);
        //         ch++;
        //     }
        //     System.out.println();
        // }

        // // 1️⃣ Sum of N natural numbers
        // int n = 5;
        // int sum = 0;
        // int i = 1;
        // while(i <= n){
        //     sum = sum + i;
        //     i++;
        // }
        // System.out.println(sum);

        // // 2️⃣ Factorial of a number
        // int fact = 1;
        // int n = 5;
        // for(int i = 1; i <= n; i++){
        //     fact = fact * i;
        // }
        // System.out.println(fact);

        // 3️⃣ Reverse the digits of a number
        // int digit = 1345;
        // int rev = 0;
        // while(digit > 0){
        //     int lastdigit = digit % 10;
        //     rev = (rev * 10) + lastdigit;
        //     digit = digit/10;
        // }
        // System.out.println(rev);

        // 4️⃣ Count digits in a number
        // int no = 1344;
        // int count = 0;
        // while(no >0){
        //     no = no/10;
        //     count++;

        // }
        // System.out.println(count);

        // 5️⃣ Check palindrome number
        // int digit = 12421;
        // int newdigit = digit;
        // int rev = 0;
        // while(digit >0){
        //     int lastdigit = digit % 10;
        //     rev = (rev*10) + lastdigit;
        //     digit = digit/10;
        // }
        // if(newdigit == rev){
        //     System.out.println("palindrome no.");
        // }else{
        //     System.out.println("Not palindrome no.");
        // };

       // 💠 Nested Loops – Pattern Printing (Level 2 – Core Practice)
       // 6️⃣ Square pattern of stars
       //    for(int i = 1; i <=5; i++){
       //     System.out.println("* * * *");
        //    }


        // 7️⃣ Right angled triangle of stars
        // *
        // **
        // ***
        // ****
       // *****

    //    for(int i = 1; i <=5; i++){
    //     for(int j = 1; j <= i; j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    //    }

    // 8️⃣ Inverted triangle pattern
    // *****
    // ****
    // ***
    // **
    // *

    // for(int i = 5; i >= 0; i--){
    //     for(int  j = 1; j <= i; j++){
    //         System.out.print("*");
    //     }
    //     System.out.println();
    // }


   // 9️⃣ Number pyramid
   // 1
   // 12
  // 123
  // 1234
  // 12345
//   for(int i =1; i<=5; i++){
//     for(int j = 1; j <= i; j++){
//         System.out.print(j);
//     }
//     System.out.println();
//   }

// 🔟 Character pattern (A to E)
// char ch = 'A';
// for(int i = 1; i<=5; i++){
//     for(int j = 1; j <= i; j++){
//         System.out.print(ch);
//         ch++;
//     }
//    System.out.println();
// }


    }
}
