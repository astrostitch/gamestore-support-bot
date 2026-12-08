package io.github.astrostitch.gamestore.bot;

import io.github.astrostitch.gamestore.data.StoreData;

/**
 * Brain of the customer support bot.
 *
 * <p>It understands what the customer is asking about and decides what to answer.
 * It never prints anything or reads from the keyboard: it receives data already
 * checked by the console and returns text ready to show.
 */
public class Bot {

  private final String name;

  private final StoreData storeData;

  /**
   * Creates a bot with the given name and its own store data.
   *
   * @param name the name the console gives to the bot
   */
  public Bot(String name) {
    this.name = name;
    storeData = new StoreData();
  }

  /**
   * Builds the welcome message for the customer.
   *
   * @param customerName the name the customer typed at the start
   * @return the greeting with the customer's name, the bot's name and the store's name
   */
  public String getGreeting(String customerName) {
    return "Hi, " + customerName + "!\n"
            + "I'm " + name + ", the virtual assistant of " + StoreData.STORE_NAME + ".";
  }

  /**
   * Returns the bot's name.
   *
   * @return the name of the bot
   */
  public String getName() {
    return name;
  }
}
