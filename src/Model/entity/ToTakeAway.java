package Model.entity;

/**
 * Represents a take-away sale.
 * <p>
 * This class extends {@link Sale} and is used to indicate that the sale
 * is made as a take-away order.
 * </p>
 *
 * @author hp
 */
public class ToTakeAway extends Sale {

    /**
     * Indicates whether the sale is a take-away order.
     */
    private boolean takeAway;

    /**
     * Creates a new take-away sale.
     * <p>
     * The date and subtotal are initialized using the parent {@link Sale}
     * constructor.
     * </p>
     *
     * @param takeAway true if the order is take-away, false otherwise
     */
    public ToTakeAway(boolean takeAway) {
        super();
        this.takeAway = takeAway;
    }
}