
package TypingTest;

import java.util.Scanner;
import java.time.Instant;
import java.time.Duration;
import java.lang.Math;


class TypingTest{
  public static void main(String[] args) {

    String texta = "Java is a very rhobust and secure language. Java is an Object Oriented Programming language. Java is easy to read and reliable for DSA.";


    Scanner sc = new Scanner(System.in);

    System.out.println("Press Enter to start your TypingTest: ");
    sc.nextLine();

    System.out.println(texta);
    Instant start = Instant.now();
    String userTexta = sc.nextLine();
    Instant end = Instant.now();

    Duration timea = Duration.between(start, end);

    System.out.println("Great!! calculating Words per minute");

    int worda = userTexta.trim().isEmpty() ? 0 : userTexta.split("\\s+").length;

    double minutesa = timea.toMillis() / 60000.0;

    double wpma = worda / minutesa;

    int WordPerMin = (int) wpma;

    System.out.println("Your Words per minute are : "+  WordPerMin);


    int[][] arr;

    arr = new int[texta.length() + 1][userTexta.length() + 1];
    for (int i = 0; i <texta.length(); i++){
      arr[i][0] = i+1;
    }
    for (int i = 0; i <texta.length(); i++){
      arr[0][i] = i+1;
    }


    for (int i = 1; i <=userTexta.length(); i++){
      for (int j = 1; j <= texta.length(); j++){
        if(texta.charAt(j-1) == userTexta.charAt(i-1)){
          arr[i][j] = arr[i-1][j-1];
        }
        else{
          arr[i][j] = Math.min(arr[i-1][j-1], Math.min(arr[i-1][j], arr[i][j-1])) + 1;
        }
      }
    }

    int error = arr[userTexta.length()][texta.length()];

    double accuracy = 0;
    if (!texta.isEmpty()) {
      accuracy = ((double) (texta.length() - error) / texta.length()) * 100;
    }
    accuracy = Math.max(0, accuracy);
    System.out.printf("Accuracy is: %.2f%%%n", accuracy);
    sc.close();
  }
}