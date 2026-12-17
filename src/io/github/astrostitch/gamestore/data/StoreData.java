package io.github.astrostitch.gamestore.data;

import io.github.astrostitch.gamestore.model.Game;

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

  public static final Game[] GAMES = {
    new Game("Elden ring", "XBOX series X", 39.99, 3),
    new Game("Grand theft auto VI", "PS5", 69.99, 6),
    new Game("Marvel's Spiderman 2", "PS5", 29.99, 0),
    new Game("Hollow knight: silksong", "Nintendo switch 2", 19.99, 2),
    new Game("Mario Kart World", "Nintendo Switch 2", 69.99, 8),
    new Game("Path of Exile 2", "PS5", 19.99, 15),
    new Game("Pokémon pokopia", "Nintendo Switch 2", 39.99, 3)
  };

  public Game[] getGames() {
    return GAMES;
  }

}
