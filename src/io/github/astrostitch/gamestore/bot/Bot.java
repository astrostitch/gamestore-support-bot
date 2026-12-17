package io.github.astrostitch.gamestore.bot;

import io.github.astrostitch.gamestore.data.StoreData;
import io.github.astrostitch.gamestore.model.Game;

import java.text.Normalizer;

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

  private String normalizeText(String text) {
    text = text.trim().toLowerCase();
    text = Normalizer.normalize(text, Normalizer.Form.NFD);
    text = text.replaceAll("\\p{M}", "");
    return text;
  }

  public String[] getSuggestions() {
    String[] suggestions = new String[Topic.values().length - 1];
    for (int i = 0; i < suggestions.length; i++) {
      suggestions[i] = Topic.values()[i].getDisplayName();
    }
    return suggestions;
  }

  public Topic detectTopic(String message) {
    message = normalizeText(message);

    for (Topic topic : Topic.values()) {
      if (topic.matches(message)) {
        return topic;
      }
    }
    return Topic.UNKNOWN;

  }

  private Game findGame(String title) {
    title = normalizeText(title);
    for (Game game : storeData.getGames()) {
      if (normalizeText(game.title()).contains(title) || title.contains(normalizeText(game.title()))) {
        return game;
      }
    }
    return null;
  }

  public String answerStock(String title) {
    Game game = findGame(title);
    if (game == null) {
      return "Sorry, we don't have that game in our catalog. For more info, please call " + StoreData.SUPPORT_PHONE;
    }
    if (game.stock() == 0) {
      return "Sorry, it's out of stock right now, you can wait or call " +
              StoreData.SUPPORT_PHONE + " for more information";
    }
    return "We have " + game.stock() + " copies of " +
            game.title() + " at " + game.price() + "€ for " + game.platform();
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
