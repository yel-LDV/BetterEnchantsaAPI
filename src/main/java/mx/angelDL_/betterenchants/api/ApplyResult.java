package mx.angelDL_.betterenchants.api;

/** Result of an item enchantment mutation. */
public enum ApplyResult {
    SUCCESS,
    ALREADY_PRESENT,
    NOT_PRESENT,
    INCOMPATIBLE_ITEM,
    INVALID_TIER,
    MAX_ENCHANTS_REACHED,
    ENCHANT_DISABLED,
    UNKNOWN_ENCHANT,
    CANCELLED,
    /** The item used as a source is not a BetterEnchants book. */
    NOT_A_BOOK,
    /** The book does not contain any usable enchantment. */
    BOOK_EMPTY,
    /** The target already has the enchantment at a different tier. */
    LEVEL_MISMATCH,
    /** Merging would exceed the maximum tier of the enchantment. */
    MAX_TIER,
    /** Book to book merging is disabled in the configuration. */
    BOOK_TO_BOOK_DISABLED,
    /** Applying a book to a normal item is disabled in the configuration. */
    BOOK_TO_ITEM_DISABLED
}
