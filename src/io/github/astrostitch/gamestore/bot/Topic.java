package io.github.astrostitch.gamestore.bot;

import io.github.astrostitch.gamestore.data.StoreData;

public enum Topic {

  RETURN("Returns",
          "How many days ago did you buy it?",
          "return", "refund", "exchange"),
  ORDER("Order status",
          "Please tell me your order number.",
          "order", "shipping", "deliver", "package", "tracking"),
  CONTACT("Contact customer support",
          "You can reach customer support at " + StoreData.SUPPORT_PHONE
                  + " or " + StoreData.SUPPORT_EMAIL + ".",
          "contact", "support", "customer service", "phone", "call", "email"),
  SCHEDULE("Opening hours and address",
          "We're open Monday to Saturday from 10:00 to 21:00, at 123 Game Street.",
          "hours", "open", "close", "address", "location"),
  GAME("Find a game",
          "Which game are you looking for?",
          "stock", "available", "price", "cost", "buy", "game"),
  UNKNOWN("",
          "Sorry, I didn't understand you. You can call us at " + StoreData.SUPPORT_PHONE
                  + " or ask me something else.");

  private final String displayName;
  private final String firstReply;
  private final String[] keywords;

  /**
   * Creates a topic with its data.
   *
   * @param displayName the name shown in the suggestions
   * @param firstReply  the first thing the bot says when it detects this topic
   * @param keywords    the words that give this topic away, in lowercase
   */
  Topic(String displayName, String firstReply, String... keywords) {
    this.displayName = displayName;
    this.firstReply = firstReply;
    this.keywords = keywords;
  }

  /**
   * Returns the name shown in the suggestions.
   *
   * @return the display name of the topic
   */
  public String getDisplayName() {
    return displayName;
  }

  /**
   * Returns the first thing the bot says when it detects this topic.
   *
   * @return a follow-up question or, for simple topics, the final answer
   */
  public String getFirstReply() {
    return firstReply;
  }

  /**
   * Checks whether a message talks about this topic.
   *
   * @param normalizedMessage the customer's message, already in lowercase
   * @return true if the message contains at least one of the keywords
   */
  public boolean matches(String normalizedMessage) {
    for (String keyword : keywords) {
      if (normalizedMessage.contains(keyword)) {
        return true;
      }
    }
    return false;
  }
}
