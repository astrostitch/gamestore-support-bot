package io.github.astrostitch.gamestore;


import io.github.astrostitch.gamestore.console.Console;

/**
 * Entry point of the game store support bot.
 *
 * <p>It only creates the {@link Console} and starts the conversation.
 */
public class Main {

  /**
   * Starts the application.
   *
   * @param args command-line arguments (not used)
   */
  public static void main(String[] args) {

    Console console = new Console();

    console.start();
  }
}
