
package TypingTest;

import java.util.Scanner;
import java.time.Instant;
import java.time.Duration;

class TypingTest{
  public static void main(String[] args) {
    
    String texta = "Java is a very rhobust and secure language.";
    String textb = "Java Is an Object Oriented Programming language.";
    String textc = "Java is easy to read and reliable for DSA.";


    Scanner sc = new Scanner(System.in);

    System.out.println("Press Enter to start your TypingTest: ");
    sc.nextLine();

    System.out.println(texta);
    Instant start = Instant.now();
    String userTexta = sc.nextLine();
    Instant end = Instant.now();

    Duration timea = Duration.between(start, end);



    System.out.println(textb);
    start = Instant.now();
    String userTextb = sc.nextLine();
    end = Instant.now();

    Duration timeb = Duration.between(start, end);



    System.out.println(textc);
    start = Instant.now();
    String userTextc = sc.nextLine();
    end = Instant.now();

    Duration timec = Duration.between(start, end);

    System.out.println("Great!! calculating Words per minute");

    int worda = userTexta.trim().isEmpty() ? 0 : userTexta.split("\\s+").length;
    int wordb = userTextb.trim().isEmpty() ? 0 : userTextb.split("\\s+").length;
    int wordc = userTextc.trim().isEmpty() ? 0 : userTextc.split("\\s+").length;

    double minutesa = timea.toMillis() / 60000.0;
    double minutesb = timeb.toMillis() / 60000.0;
    double minutesc = timec.toMillis() / 60000.0;

    double wpma = worda / minutesa;
    double wpmb = wordb / minutesb;
    double wpmc = wordc / minutesc;
    
    int WordPerMin = (int) ((wpma+wpmb+wpmc)/3);

    System.out.println("Your Words per minute are : "+  WordPerMin);

  }
}
