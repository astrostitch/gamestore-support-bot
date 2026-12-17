package io.github.astrostitch.gamestore.console;

import io.github.astrostitch.gamestore.bot.Bot;
import io.github.astrostitch.gamestore.bot.Topic;

import java.util.Scanner;

/**
 * Text interface of the support bot: the only class that talks to the customer.
 *
 * <p>It shows messages on screen, reads what the customer types, checks that the
 * answers are valid and guides the conversation step by step. It never decides what
 * to answer: it asks the {@link Bot} for that.
 */
public class Console {
  private static final String BOT_NAME = "Pixy";
  private static final Scanner sc = new Scanner(System.in);
  private String customerName;

  private final Bot bot;

  /**
   * Creates the console and the bot it talks to, named {@link #BOT_NAME}.
   */
  public Console() {
    bot = new Bot(BOT_NAME);
  }

  private void showSuggestions() {
    String[] suggestions = bot.getSuggestions();
    showBotMessage("I can help you with: ");
    for (String suggestion : suggestions) {
      System.out.println("  • " + suggestion);
    }
  }

  private void handleMessage(String message) {
    Topic topic = bot.detectTopic(message);
    switch (topic) {
      case RETURN -> showBotMessage(topic + "I can't help you with that yet");
      case ORDER -> showBotMessage(topic + "I can't help you with that yet");
      case CONTACT -> {
        showBotMessage(topic.getFirstReply());
      }
      case SCHEDULE -> {
        showBotMessage(topic.getFirstReply());
      }
      case GAME -> {
        String title = askText(topic.getFirstReply());
        showBotMessage(bot.answerStock(title));
      }
      case UNKNOWN -> {
        showBotMessage(topic.getFirstReply());
        showSuggestions();
      }
    }
  }

  private void showBotMessage(String message) {
    System.out.println(bot.getName() + ": " + message);
  }

  /**
   * Asks the customer a question and keeps asking until the answer is not blank.
   *
   * @param question the question to show to the customer
   * @return the text the customer typed, never empty or made only of spaces
   */
  private String askText(String question) {

    String text;
    showBotMessage(question);
    System.out.print("You: ");
    text = sc.nextLine();

    while (text.isBlank()) {
      showBotMessage("Sorry, I didn't catch that. Could you type it again?");
      System.out.print("You: ");
      text = sc.nextLine();
    }
    return text;
  }
  
  /**
   * Asks the customer for their name and stores it in {@code customerName}.
   */
  private void askCustomerName() {
    customerName = askText("Hi, What's your name?");
  }

  /**
   * Starts the conversation with the customer.
   */
  public void start() {
    askCustomerName();
    showBotMessage(bot.getGreeting(customerName));
    showSuggestions();
    String message = askText("How can I help you today?");
    handleMessage(message);
  }
}
