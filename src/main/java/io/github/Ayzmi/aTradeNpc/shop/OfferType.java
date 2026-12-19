package io.github.Ayzmi.aTradeNpc.shop;

public enum OfferType {
    /** Customer gives 1-2 items and receives an item. */
    TRADE,
    /** Customer pays money and receives an item. */
    BUY,
    /** Customer gives an item and receives money. */
    SELL,
    /** Customer pays money and the console runs a configured command (admin shops only). */
    COMMAND
}
