package io.github.astrostitch.gamestore.data;

/**
 * Data of the video game store that the bot uses to answer.
 *
 * <p>In version 1 the data is kept in the code. In version 2 this class will load it
 * from a JSON file, and it will be the only class that changes.
 */
public class StoreData {

  /** Name of the store, shown in the bot's greeting. */
  public static final String STORE_NAME = "PixelKingdom";
  public static final String SUPPORT_PHONE = "687 49 65 78";
  public static final String SUPPORT_EMAIL = "pixelkingdom@support.com";

}
