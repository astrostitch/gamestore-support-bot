package io.github.astrostitch.gamestore.console;

import java.util.Scanner;

public class Console {

  private static final Scanner sc = new Scanner(System.in);
  private String customerName;


  public Console () {
  }

  private String askText(String question) {
    String text;
    System.out.println(question);
    System.out.print("You: ");
    text = sc.nextLine();

    while (text.isBlank()) {
      System.out.println("sorry, I need your name, can you repeat please?");
      System.out.print("You: ");
      text = sc.nextLine();
    }
    return text;
  }
  private void askCustomerName() {
    customerName = askText("Hi, What's your name?");
  }

  public void start() {
    askCustomerName();
    System.out.println("Hi, " + customerName);
  }
}
